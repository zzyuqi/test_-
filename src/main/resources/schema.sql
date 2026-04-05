-- H2 数据库初始化脚本
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 插入测试用户（如果不存在）
MERGE INTO users (username, password, email) KEY(username) VALUES ('admin', '123456', 'admin@example.com');
MERGE INTO users (username, password, email) KEY(username) VALUES ('user', '111111', 'user@example.com');
MERGE INTO users (username, password, email) KEY(username) VALUES ('test', 'test123', 'test@example.com');