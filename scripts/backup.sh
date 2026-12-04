#!/usr/bin/env bash
set -uo pipefail

DEST=/root/backups
# 精确到秒并带上 PID，避免同一分钟（甚至同一秒）内重复运行相互覆盖
STAMP=$(date +%F-%H%M%S-$$)
KEEP_DAYS=7
mkdir -p "$DEST"

# 排除项写在路径之前，且用尾部通配，避免把自己套进去
tar czf "$DEST/etc-$STAMP.tar.gz" \
    --exclude='etc/ssh/ssh_host_*' \
    -C / etc 2>/dev/null

tar czf "$DEST/root-$STAMP.tar.gz" \
    --exclude='root/backups*' \
    --exclude='root/.cache' \
    -C / root 2>/dev/null

find "$DEST" -name '*.tar.gz' -mtime +"$KEEP_DAYS" -delete

bad=0
for f in "$DEST/etc-$STAMP.tar.gz" "$DEST/root-$STAMP.tar.gz"; do
    if [ -s "$f" ] && tar tzf "$f" >/dev/null 2>&1; then
        printf '  ok   %s (%s)\n' "$(basename "$f")" "$(du -h "$f" | cut -f1)"
    else
        printf '  坏   %s\n' "$(basename "$f")"; bad=1
    fi
done

if [ "$bad" -eq 0 ]; then
    echo "[$(date '+%F %T')] OK   总计 $(du -sh "$DEST" | cut -f1)"
else
    echo "[$(date '+%F %T')] FAIL 有包异常"
    exit 1
fi
