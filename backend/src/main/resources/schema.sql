-- 用户表
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    phone VARCHAR(20) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    nickname VARCHAR(100),
    avatar VARCHAR(255),
    gender VARCHAR(10),
    address VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 订单表
CREATE TABLE orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    publisher_id BIGINT NOT NULL,
    taker_id BIGINT,
    pet_name VARCHAR(100) NOT NULL,
    pet_type VARCHAR(50) NOT NULL,
    pet_age INT,
    pet_gender VARCHAR(10),
    pet_breed VARCHAR(100),
    pet_weight DECIMAL(5,2),
    address VARCHAR(255) NOT NULL,
    walk_date DATE NOT NULL,
    walk_time VARCHAR(50) NOT NULL,
    duration INT NOT NULL,
    reward DECIMAL(10,2) NOT NULL,
    remark TEXT,
    status VARCHAR(20) DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 消息通知表
CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    type VARCHAR(50) NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 插入测试数据
-- 默认密码都是 123456 (BCrypt加密后的)
INSERT INTO users (phone, password, nickname, gender, address) VALUES
('13800138000', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '小明', '男', '北京市朝阳区'),
('13800138001', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '小红', '女', '北京市海淀区'),
('13800138002', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '小李', '男', '北京市西城区');

-- 插入测试订单
INSERT INTO orders (publisher_id, pet_name, pet_type, pet_age, pet_gender, pet_breed, pet_weight, address, walk_date, walk_time, duration, reward, remark, status) VALUES
(1, '旺财', '狗', 3, '公', '金毛犬', 25.5, '北京市朝阳区望京SOHO', '2026-05-10', '09:00-10:00', 60, 50.00, '狗狗很温顺，需要牵好绳子', 'PENDING'),
(1, '咪咪', '猫', 2, '母', '英短蓝猫', 4.5, '北京市朝阳区望京SOHO', '2026-05-11', '14:00-15:00', 60, 30.00, '猫咪比较胆小，需要安静', 'PENDING'),
(2, '豆豆', '狗', 1, '公', '柯基犬', 12.0, '北京市海淀区中关村', '2026-05-10', '16:00-17:00', 60, 45.00, '精力充沛，需要多跑跑', 'PENDING');
