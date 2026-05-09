-- ==========================================
-- 宠物遛弯接单平台 - 全新数据库表结构
-- ==========================================

-- 用户表
CREATE TABLE pet_users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    phone VARCHAR(20) NOT NULL UNIQUE COMMENT '手机号',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    nickname VARCHAR(50) COMMENT '昵称',
    avatar VARCHAR(500) COMMENT '头像',
    gender VARCHAR(10) COMMENT '性别',
    address VARCHAR(300) COMMENT '地址',
    bio VARCHAR(500) COMMENT '个人简介',
    rating DECIMAL(3,2) DEFAULT 5.00 COMMENT '评分',
    order_count INT DEFAULT 0 COMMENT '完成订单数',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 宠物信息表
CREATE TABLE pet_info (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    owner_id BIGINT NOT NULL COMMENT '主人ID',
    pet_name VARCHAR(50) NOT NULL COMMENT '宠物名字',
    pet_type VARCHAR(30) NOT NULL COMMENT '宠物类型',
    breed VARCHAR(50) COMMENT '品种',
    age INT COMMENT '年龄',
    gender VARCHAR(10) COMMENT '性别',
    weight DECIMAL(5,2) COMMENT '体重(kg)',
    avatar VARCHAR(500) COMMENT '宠物头像',
    personality VARCHAR(300) COMMENT '性格',
    special_needs VARCHAR(500) COMMENT '特殊需求',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (owner_id) REFERENCES pet_users(id)
);

-- 遛狗订单表
CREATE TABLE pet_orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    publisher_id BIGINT NOT NULL COMMENT '发布者ID',
    taker_id BIGINT COMMENT '接单者ID',
    pet_id BIGINT NOT NULL COMMENT '宠物ID',
    order_title VARCHAR(150) NOT NULL COMMENT '订单标题',
    description TEXT COMMENT '订单描述',
    service_address VARCHAR(300) NOT NULL COMMENT '服务地址',
    service_date DATE NOT NULL COMMENT '服务日期',
    start_time VARCHAR(20) NOT NULL COMMENT '开始时间',
    duration INT NOT NULL COMMENT '服务时长(分钟)',
    reward DECIMAL(10,2) NOT NULL COMMENT '酬劳',
    order_status VARCHAR(20) DEFAULT 'PENDING' COMMENT '状态',
    publish_remark VARCHAR(500) COMMENT '发布者备注',
    take_remark VARCHAR(500) COMMENT '接单者备注',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (publisher_id) REFERENCES pet_users(id),
    FOREIGN KEY (taker_id) REFERENCES pet_users(id),
    FOREIGN KEY (pet_id) REFERENCES pet_info(id)
);

-- ==========================================
-- 插入全新测试数据
-- ==========================================

-- 测试用户
INSERT INTO pet_users (phone, password, nickname, gender, address, bio, rating, order_count) VALUES
('13900000001', '123456', '萌宠守护', '女', '上海市浦东新区张江', '专业宠物护理师，5年经验', 4.9, 32),
('13900000002', '123456', '遛狗达人', '男', '上海市徐汇区', '热爱狗狗，每天都想遛', 4.7, 28),
('13900000003', '123456', '宠物保姆', '女', '上海市黄浦区', '温柔耐心，爱护小动物', 4.8, 25);

-- 测试宠物
INSERT INTO pet_info (owner_id, pet_name, pet_type, breed, age, gender, weight, personality, special_needs) VALUES
(1, '球球', '狗狗', '柯基', 2, '公', 12.5, '活泼好动，喜欢玩飞盘', '需要牵绳，不喜欢大狗狗'),
(1, '咪咪', '猫咪', '布偶', 3, '母', 5.2, '安静粘人', '需要梳毛'),
(2, '豆豆', '狗狗', '金毛', 4, '公', 28.0, '性格温顺，见人就摇尾巴', '需要捡屎袋'),
(3, '糖糖', '狗狗', '柴犬', 1, '母', 8.5, '有点小倔强，很可爱', '需要带零食');

-- 测试订单
INSERT INTO pet_orders (publisher_id, pet_id, order_title, description, service_address, service_date, start_time, duration, reward, order_status, publish_remark) VALUES
(1, 1, '下午3-4点遛球球', '需要帮忙下午遛我的柯基，顺便在小区里跑跑', '上海市浦东新区张江路100号', '2026-05-10', '15:00', 60, 60.00, 'PENDING', '球球很活泼，请多陪它玩'),
(2, 3, '早晨8-9点遛金毛', '需要帮忙遛我的大金毛，它很听话', '上海市徐汇区衡山路50号', '2026-05-10', '08:00', 60, 70.00, 'PENDING', '豆豆喜欢和小朋友玩'),
(1, 2, '上门喂猫+陪玩', '需要上门帮忙喂猫，顺便陪玩一下', '上海市浦东新区张江路100号', '2026-05-11', '10:00', 45, 45.00, 'PENDING', '猫砂在卫生间，麻烦清理'),
(3, 4, '傍晚遛柴犬', '需要帮忙傍晚遛一下糖糖', '上海市黄浦区南京东路88号', '2026-05-11', '17:30', 45, 55.00, 'PENDING', '糖糖喜欢闻花香');
