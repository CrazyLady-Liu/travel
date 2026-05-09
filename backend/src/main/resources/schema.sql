-- 物业用户表
CREATE TABLE IF NOT EXISTS property_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    role VARCHAR(50) DEFAULT 'PROPERTY',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 来访记录表
CREATE TABLE IF NOT EXISTS visitor_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    visitor_name VARCHAR(100) NOT NULL,
    visitor_phone VARCHAR(20) NOT NULL,
    visitor_id_card VARCHAR(50),
    visitor_company VARCHAR(255),
    visited_person VARCHAR(100) NOT NULL,
    visited_department VARCHAR(100),
    visit_reason TEXT NOT NULL,
    visit_time DATETIME NOT NULL,
    leave_time DATETIME,
    status VARCHAR(50) DEFAULT 'VISITING',
    remark TEXT,
    created_by BIGINT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 插入测试数据
INSERT INTO property_user (username, password, name, phone, role) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '物业管理员', '13800138000', 'ADMIN'),
('property1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '物业前台', '13800138001', 'PROPERTY');
