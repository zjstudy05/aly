-- =============================================================
-- 名片管理系统（ssmdemo_ch04）数据库脚本
-- 适用：MySQL 5.7 / 8.0
-- 特点：全部使用 IF NOT EXISTS / 条件插入，不会删除或覆盖已有数据，
--       可以在已经存在 jdbcdb2025 的机器上安全重复执行。
-- 执行：mysql -u root -p < ssm_ch04.sql
-- =============================================================

CREATE DATABASE IF NOT EXISTS jdbcdb2025
  DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE jdbcdb2025;

-- ----------------------------
-- 用户表
-- ----------------------------
CREATE TABLE IF NOT EXISTS usertable (
  id    INT         NOT NULL AUTO_INCREMENT COMMENT '主键',
  uname VARCHAR(50) NOT NULL                COMMENT '用户名',
  upwd  VARCHAR(32) NOT NULL                COMMENT '密码（MD5Util 加密后的 32 位小写串）',
  PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- ----------------------------
-- 名片表（字段名必须与 CardMapper.xml 中的 logoName 一致）
-- ----------------------------
CREATE TABLE IF NOT EXISTS cardtable (
  id        INT         NOT NULL AUTO_INCREMENT COMMENT '主键',
  name      VARCHAR(50) NOT NULL                COMMENT '姓名',
  telephone VARCHAR(20) NOT NULL                COMMENT '电话号码',
  email     VARCHAR(50) DEFAULT NULL            COMMENT '电子邮箱',
  company   VARCHAR(50) DEFAULT NULL            COMMENT '单位',
  post      VARCHAR(50) DEFAULT NULL            COMMENT '职位',
  address   VARCHAR(50) DEFAULT NULL            COMMENT '地址',
  logoName  VARCHAR(30) DEFAULT NULL            COMMENT '照片文件名，存放在 static/images 下',
  user_id   INT         DEFAULT NULL            COMMENT '所属用户（本章未使用，保留）',
  PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- ----------------------------
-- 测试账号：admin / 123456
-- 该串按 MD5Util.MD5("123456") 的规则算出（MD5("1" + "abc" + "23456")），
-- 若修改 MD5Util 中的盐值，需要重新计算。
-- 仅在账号不存在时插入。
-- ----------------------------
INSERT INTO usertable (uname, upwd)
SELECT 'admin', '78f8a7ae700c91db09facb05a675432b' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM usertable WHERE uname = 'admin');

-- ----------------------------
-- 示例名片：仅在名片表为空时插入（共 6 条，可演示每页 5 条的分页）
-- ----------------------------
INSERT INTO cardtable (name, telephone, email, company, post, address, logoName)
SELECT * FROM (
  SELECT '张三' AS name, '13800138000' AS telephone, 'zhangsan@example.com' AS email,
         '腾讯科技' AS company, '高级工程师' AS post, '深圳市南山区科技园' AS address, '3311730361.jpg' AS logoName
  UNION ALL
  SELECT '李四', '13900139000', 'lisi@example.com', '阿里巴巴', '产品经理', '杭州市余杭区文一西路', '5148538886.jpg'
  UNION ALL
  SELECT '王五', '13700137000', 'wangwu@example.com', '百度', '测试工程师', '北京市海淀区上地十街', '7177403942.jpg'
  UNION ALL
  SELECT '赵六', '13600136000', 'zhaoliu@example.com', '字节跳动', 'UI 设计师', '北京市海淀区知春路', '20210102054604322.jpg'
  UNION ALL
  SELECT '钱七', '13500135000', 'qianqi@example.com', '京东', '运营经理', '北京市大兴区亦庄', '20240495220342909.jpg'
  UNION ALL
  SELECT '孙八', '13400134000', 'sunba@example.com', '美团', '数据分析师', '北京市朝阳区望京', '20240495220357048.jpg'
) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM cardtable);
