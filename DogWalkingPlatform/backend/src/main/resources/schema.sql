-- ==========================================
-- 遛狗接单平台 - 数据库表结构设计
-- ==========================================

-- 用户表
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    phone VARCHAR(20) NOT NULL UNIQUE COMMENT '手机号',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    nickname VARCHAR(50) COMMENT '昵称',
    avatar VARCHAR(255) COMMENT '头像',
    gender VARCHAR(10) COMMENT '性别',
    address VARCHAR(255) COMMENT '地址',
    bio VARCHAR(500) COMMENT '个人简介',
    rating DECIMAL(3,2) DEFAULT 5.00 COMMENT '评分',
    total_orders INT DEFAULT 0 COMMENT '完成订单数',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 宠物表
CREATE TABLE pets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    owner_id BIGINT NOT NULL COMMENT '主人ID',
    name VARCHAR(50) NOT NULL COMMENT '宠物名字',
    type VARCHAR(20) NOT NULL COMMENT '宠物类型（狗/猫/其他）',
    breed VARCHAR(50) COMMENT '品种',
    age INT COMMENT '年龄（岁）',
    gender VARCHAR(10) COMMENT '性别',
    weight DECIMAL(5,2) COMMENT '体重（kg）',
    avatar VARCHAR(255) COMMENT '宠物头像',
    personality VARCHAR(200) COMMENT '性格描述',
    special_needs VARCHAR(500) COMMENT '特殊需求',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (owner_id) REFERENCES users(id)
);

-- 订单表
CREATE TABLE orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    publisher_id BIGINT NOT NULL COMMENT '发布者ID',
    taker_id BIGINT COMMENT '接单者ID',
    pet_id BIGINT NOT NULL COMMENT '宠物ID',
    title VARCHAR(100) NOT NULL COMMENT '订单标题',
    description TEXT COMMENT '订单描述',
    address VARCHAR(255) NOT NULL COMMENT '服务地址',
    longitude DECIMAL(10,6) COMMENT '经度',
    latitude DECIMAL(10,6) COMMENT '纬度',
    service_date DATE NOT NULL COMMENT '服务日期',
    start_time VARCHAR(20) NOT NULL COMMENT '开始时间',
    duration INT NOT NULL COMMENT '服务时长（分钟）',
    reward DECIMAL(10,2) NOT NULL COMMENT '酬劳',
    status VARCHAR(20) DEFAULT 'PENDING' COMMENT '状态（PENDING待接单/IN_PROGRESS进行中/COMPLETED已完成/CANCELLED已取消）',
    publisher_remark VARCHAR(500) COMMENT '发布者备注',
    taker_remark VARCHAR(500) COMMENT '接单者备注',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (publisher_id) REFERENCES users(id),
    FOREIGN KEY (taker_id) REFERENCES users(id),
    FOREIGN KEY (pet_id) REFERENCES pets(id)
);

-- 通知表
CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL COMMENT '接收者ID',
    type VARCHAR(30) NOT NULL COMMENT '通知类型',
    title VARCHAR(100) NOT NULL COMMENT '标题',
    content TEXT NOT NULL COMMENT '内容',
    related_order_id BIGINT COMMENT '关联订单ID',
    is_read BOOLEAN DEFAULT FALSE COMMENT '是否已读',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 订单评价表
CREATE TABLE reviews (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL COMMENT '订单ID',
    reviewer_id BIGINT NOT NULL COMMENT '评价者ID',
    reviewed_user_id BIGINT NOT NULL COMMENT '被评价者ID',
    rating INT NOT NULL COMMENT '评分（1-5星）',
    comment VARCHAR(500) COMMENT '评价内容',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders(id),
    FOREIGN KEY (reviewer_id) REFERENCES users(id),
    FOREIGN KEY (reviewed_user_id) REFERENCES users(id)
);

-- ==========================================
-- 初始化测试数据
-- ==========================================

-- 测试用户 (密码都是 123456，BCrypt加密后的值)
INSERT INTO users (phone, password, nickname, gender, address, bio, rating, total_orders) VALUES
('13800138000', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '小狗爱好者', '男', '北京市朝阳区望京SOHO', '热爱宠物，有丰富的遛狗经验', 4.8, 25),
('13800138001', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '猫咪铲屎官', '女', '北京市海淀区中关村', '专业宠物护理师，温柔有耐心', 4.9, 42),
('13800138002', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '宠物达人', '男', '北京市西城区金融街', '自家有两只狗，空闲时间多', 4.7, 18);

-- 测试宠物
INSERT INTO pets (owner_id, name, type, breed, age, gender, weight, personality, special_needs) VALUES
(1, '旺财', '狗', '金毛犬', 3, '公', 25.5, '性格温顺，喜欢和人亲近', '需要牵好绳子，不喜欢其他狗'),
(1, '咪咪', '猫', '英短蓝猫', 2, '母', 4.5, '性格安静，比较胆小', '需要保持环境安静'),
(2, '豆豆', '狗', '柯基犬', 1, '公', 12.0, '精力充沛，活泼好动', '需要足够的运动量'),
(2, '花花', '猫', '布偶猫', 4, '母', 5.2, '性格粘人，喜欢撒娇', '每天需要梳毛');

-- 测试订单
INSERT INTO orders (publisher_id, pet_id, title, description, address, service_date, start_time, duration, reward, status, publisher_remark) VALUES
(1, 1, '下午遛狗服务', '需要帮忙下午遛我家旺财，1小时时间', '北京市朝阳区望京SOHO', '2026-05-10', '14:00', 60, 50.00, 'PENDING', '请带好垃圾袋，注意安全'),
(2, 3, '清晨遛狗', '早上帮忙遛狗，需要顺便喂一下', '北京市海淀区中关村', '2026-05-10', '08:00', 45, 40.00, 'PENDING', '狗粮在柜子里'),
(1, 2, '猫咪陪伴', '需要上门喂猫和清理猫砂', '北京市朝阳区望京SOHO', '2026-05-11', '10:00', 30, 30.00, 'PENDING', '猫咪比较怕生，请轻一点'),
(2, 4, '遛猫散步', '带猫咪去附近公园散步', '北京市海淀区中关村', '2026-05-12', '16:00', 40, 35.00, 'PENDING', '猫咪习惯用猫绳');