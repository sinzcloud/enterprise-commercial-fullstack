SET NAMES utf8mb4;
SET character_set_client = utf8mb4;
SET character_set_connection = utf8mb4;
SET character_set_results = utf8mb4;

CREATE DATABASE IF NOT EXISTS website_api DEFAULT CHARACTER SET utf8mb4 DEFAULT COLLATE utf8mb4_general_ci;
USE website_api;

CREATE TABLE IF NOT EXISTS sys_user (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL,
  password VARCHAR(100) NOT NULL,
  nickname VARCHAR(50),
  email VARCHAR(100),
  phone VARCHAR(50),
  status TINYINT NOT NULL DEFAULT 1,
  remark VARCHAR(500),
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS sys_role (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  role_code VARCHAR(50) NOT NULL,
  role_name VARCHAR(50) NOT NULL,
  status TINYINT NOT NULL DEFAULT 1,
  remark VARCHAR(500),
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_role_code (role_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS sys_menu (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  parent_id BIGINT UNSIGNED NOT NULL DEFAULT 0,
  menu_name VARCHAR(50) NOT NULL,
  path VARCHAR(200),
  component VARCHAR(200),
  permission VARCHAR(100),
  icon VARCHAR(50),
  menu_type TINYINT NOT NULL DEFAULT 1 COMMENT '1菜单 2按钮',
  sort INT NOT NULL DEFAULT 0,
  visible TINYINT NOT NULL DEFAULT 1,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS sys_user_role (
  user_id BIGINT UNSIGNED NOT NULL,
  role_id BIGINT UNSIGNED NOT NULL,
  PRIMARY KEY(user_id, role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS sys_role_menu (
  role_id BIGINT UNSIGNED NOT NULL,
  menu_id BIGINT UNSIGNED NOT NULL,
  PRIMARY KEY(role_id, menu_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS sys_oper_log (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  username VARCHAR(50),
  operation VARCHAR(100),
  method VARCHAR(10),
  uri VARCHAR(255),
  params TEXT,
  ip VARCHAR(64),
  success TINYINT NOT NULL DEFAULT 1,
  error_msg TEXT,
  cost_ms BIGINT DEFAULT 0,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY(id),
  KEY idx_username(username),
  KEY idx_created_at(created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS cms_banner (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  title VARCHAR(100) NOT NULL,
  subtitle VARCHAR(255),
  image_url VARCHAR(500),
  link_url VARCHAR(500),
  sort INT NOT NULL DEFAULT 0,
  status TINYINT NOT NULL DEFAULT 1,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS cms_article (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  title VARCHAR(150) NOT NULL,
  category VARCHAR(50),
  summary VARCHAR(500),
  cover_url VARCHAR(500),
  content TEXT,
  sort INT NOT NULL DEFAULT 0,
  status TINYINT NOT NULL DEFAULT 1,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS cms_case (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  title VARCHAR(150) NOT NULL,
  industry VARCHAR(80),
  tech_stack VARCHAR(255),
  cover_url VARCHAR(500),
  summary VARCHAR(500),
  content TEXT,
  sort INT NOT NULL DEFAULT 0,
  status TINYINT NOT NULL DEFAULT 1,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS file_resource (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  original_name VARCHAR(255) NOT NULL,
  file_name VARCHAR(255) NOT NULL,
  file_url VARCHAR(500) NOT NULL,
  bucket VARCHAR(100),
  content_type VARCHAR(100),
  size_bytes BIGINT DEFAULT 0,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS contact_inquiry (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  name VARCHAR(50) NOT NULL,
  phone VARCHAR(50),
  email VARCHAR(100),
  company VARCHAR(100),
  requirement VARCHAR(1000) NOT NULL,
  source VARCHAR(100),
  status TINYINT NOT NULL DEFAULT 0,
  remark VARCHAR(500),
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS ai_chat_message (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  role VARCHAR(20) NOT NULL,
  content TEXT NOT NULL,
  provider VARCHAR(50),
  model VARCHAR(100),
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

INSERT IGNORE INTO sys_user(id,username,password,nickname,email,phone,status,remark)
VALUES(1,'admin','$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36ijA3VcYlMRtV0ZJw5HHZC','超级管理员','admin@example.com','13800000000',1,'系统内置管理员');

INSERT IGNORE INTO sys_role(id,role_code,role_name,status,remark)
VALUES(1,'admin','超级管理员',1,'拥有全部权限');

INSERT IGNORE INTO sys_user_role(user_id, role_id) VALUES(1,1);

INSERT IGNORE INTO sys_menu(id,parent_id,menu_name,path,component,permission,icon,menu_type,sort,visible) VALUES
(1,0,'仪表盘','/dashboard','Dashboard','dashboard:view','Monitor',1,1,1),
(2,0,'用户管理','/system/users','UserManage','user:list','User',1,10,1),
(3,2,'新增用户',NULL,NULL,'user:add',NULL,2,11,1),
(4,2,'编辑用户',NULL,NULL,'user:edit',NULL,2,12,1),
(5,2,'删除用户',NULL,NULL,'user:delete',NULL,2,13,1),
(6,0,'角色管理','/system/roles','RoleManage','role:list','Avatar',1,20,1),
(7,6,'新增角色',NULL,NULL,'role:add',NULL,2,21,1),
(8,6,'编辑角色',NULL,NULL,'role:edit',NULL,2,22,1),
(9,6,'删除角色',NULL,NULL,'role:delete',NULL,2,23,1),
(10,0,'菜单权限','/system/menus','MenuManage','menu:list','Menu',1,30,1),
(11,0,'Banner管理','/cms/banners','BannerManage','banner:list','Picture',1,40,1),
(12,0,'文章管理','/cms/articles','ArticleManage','article:list','Tickets',1,50,1),
(13,0,'案例管理','/cms/cases','CaseManage','case:list','Collection',1,60,1),
(14,0,'MinIO文件','/files','FileManage','file:list','FolderOpened',1,70,1),
(15,0,'咨询记录','/inquiries','InquiryList','inquiry:list','MessageBox',1,80,1),
(16,0,'操作日志','/logs','OperLog','log:list','Document',1,90,1),
(17,0,'AI客服','/ai-chat','AiChat','chat:use','ChatDotRound',1,100,1),
(18,0,'数据大屏','/big-screen','BigScreen','screen:view','DataAnalysis',1,110,1);

INSERT IGNORE INTO sys_role_menu(role_id, menu_id)
SELECT 1, id FROM sys_menu;

INSERT INTO cms_banner(title,subtitle,link_url,sort,status)
SELECT '企业数字化系统建设','官网、后台、权限、文件、AI客服、数据大屏一站式方案','/contact',1,1
WHERE NOT EXISTS (SELECT 1 FROM cms_banner);

INSERT INTO cms_article(title,category,summary,content,sort,status)
SELECT '商业后台为什么需要 RBAC','权限系统','按钮权限 + 后端权限校验，才是真正企业级 RBAC。','RBAC 包含用户、角色、菜单、按钮、接口权限。',1,1
WHERE NOT EXISTS (SELECT 1 FROM cms_article);

INSERT INTO cms_case(title,industry,tech_stack,summary,content,sort,status)
SELECT '企业官网 + 商业后台系统','软件服务','Nuxt3,Vue3,Spring Boot,MySQL,MinIO,AI,ECharts','接单级企业官网与后台管理模板。','包含权限、日志、CMS、文件、AI客服、数据大屏。',1,1
WHERE NOT EXISTS (SELECT 1 FROM cms_case);
