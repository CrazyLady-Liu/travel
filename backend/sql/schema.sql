CREATE DATABASE IF NOT EXISTS visitor_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE visitor_system;

-- 物业用户表
CREATE TABLE IF NOT EXISTS property_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    name VARCHAR(100) NOT NULL COMMENT '姓名',
    phone VARCHAR(20) COMMENT '手机号',
    role VARCHAR(50) DEFAULT 'PROPERTY' COMMENT '角色',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='物业用户表';

-- 来访记录表
CREATE TABLE IF NOT EXISTS visitor_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
    visitor_name VARCHAR(100) NOT NULL COMMENT '访客姓名',
    visitor_phone VARCHAR(20) NOT NULL COMMENT '访客手机号',
    visitor_id_card VARCHAR(50) COMMENT '访客身份证号',
    visitor_company VARCHAR(255) COMMENT '访客单位',
    visited_person VARCHAR(100) NOT NULL COMMENT '受访人',
    visited_department VARCHAR(100) COMMENT '受访部门',
    visit_reason TEXT NOT NULL COMMENT '来访事由',
    visit_time DATETIME NOT NULL COMMENT '到访时间',
    leave_time DATETIME COMMENT '离开时间',
    status VARCHAR(50) DEFAULT 'VISITING' COMMENT '状态：VISITING/LEFT',
    remark TEXT COMMENT '备注',
    created_by BIGINT COMMENT '创建人ID',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_visitor_name (visitor_name),
    INDEX idx_visited_person (visited_person),
    INDEX idx_visit_time (visit_time),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='来访记录表';

-- 插入测试数据
INSERT INTO property_user (username, password, name, phone, role) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '物业管理员', '13800138000', 'ADMIN'),
('property1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '物业前台', '13800138001', 'PROPERTY');

-- 注意：上面的密码是BCrypt加密后的 "123456"
