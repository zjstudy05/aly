#!/usr/bin/env bash
set -uo pipefail

# 缓存保留天数（journal 和 /tmp 按此阈值清理）
KEEP_DAYS=7

log() { printf '[%s] %s\n' "$(date '+%F %T')" "$*"; }

log "==== 开始清理 ===="

# 1. apt 包缓存：clean 清全部已下载 deb，autoclean 清仓库中已失效的索引
before=$(du -sm /var/cache/apt/archives 2>/dev/null | cut -f1)
apt-get clean
apt-get autoclean -qq
after=$(du -sm /var/cache/apt/archives 2>/dev/null | cut -f1)
log "apt 缓存: ${before:-0}M -> ${after:-0}M"

# 2. systemd journal：只保留最近 7 天
log "journal 清理前: $(journalctl --disk-usage 2>/dev/null)"
journalctl --vacuum-time="${KEEP_DAYS}d" 2>&1
log "journal 清理后: $(journalctl --disk-usage 2>/dev/null)"

# 3. pip 下载缓存（可安全重新下载）
if [ -d /root/.cache/pip ]; then
    rm -rf /root/.cache/pip
    log "pip 缓存已清理"
fi

# 4. /tmp 中超过 7 天的普通文件；跳过 systemd/snap 私有临时目录
n=$(find /tmp -xdev -mindepth 1 \
    \( -path '/tmp/systemd-private-*' -o -path '/tmp/snap-private-tmp' \) -prune -o \
    -type f -mtime +"$KEEP_DAYS" -print -delete 2>/dev/null | wc -l)
find /tmp -xdev -mindepth 1 -depth -type d -empty -mtime +"$KEEP_DAYS" -delete 2>/dev/null
log "/tmp 清理了 ${n} 个超过 ${KEEP_DAYS} 天的文件"

log "==== 清理完成 ===="
