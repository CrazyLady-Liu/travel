-- 用户表
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    phone VARCHAR(20) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100) NOT NULL,
    id_card VARCHAR(20),
    role VARCHAR(20) DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 科室表
CREATE TABLE department (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 医生表
CREATE TABLE doctor (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department_id BIGINT NOT NULL,
    title VARCHAR(50),
    avatar VARCHAR(255),
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 医生可预约时间表
CREATE TABLE doctor_schedule (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    doctor_id BIGINT NOT NULL,
    date DATE NOT NULL,
    time_slot VARCHAR(20) NOT NULL,
    max_patients INT DEFAULT 10,
    booked_count INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 预约表
CREATE TABLE appointment (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    doctor_id BIGINT NOT NULL,
    department_id BIGINT NOT NULL,
    schedule_id BIGINT NOT NULL,
    appointment_date DATE NOT NULL,
    time_slot VARCHAR(20) NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',
    remark TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 插入测试数据
-- 默认密码都是 123456 (BCrypt加密后的)
INSERT INTO users (phone, password, name, id_card, role) VALUES
('13800138000', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '张三', '110101199001011234', 'USER'),
('13800138001', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '管理员', '110101198001011234', 'ADMIN');

INSERT INTO department (name, description) VALUES
('内科', '内科诊疗，包括心血管、呼吸、消化等疾病'),
('外科', '外科手术及相关疾病治疗'),
('儿科', '儿童疾病诊疗'),
('妇产科', '妇科及产科疾病诊疗'),
('眼科', '眼科疾病诊疗'),
('口腔科', '口腔疾病诊疗');

INSERT INTO doctor (name, department_id, title, description) VALUES
('李医生', 1, '主任医师', '从事内科临床工作20年，擅长心血管疾病诊治'),
('王医生', 1, '副主任医师', '呼吸系统疾病专家'),
('张医生', 2, '主任医师', '普外科专家，擅长微创手术'),
('刘医生', 3, '副主任医师', '儿科常见病、多发病诊治'),
('陈医生', 4, '主任医师', '妇产科专家'),
('赵医生', 5, '副主任医师', '眼科疾病诊治'),
('孙医生', 6, '主任医师', '口腔种植、正畸专家');

-- 插入医生排班
INSERT INTO doctor_schedule (doctor_id, date, time_slot, max_patients, booked_count) VALUES
(1, DATEADD('DAY', 1, CURRENT_DATE), 'MORNING', 10, 0),
(1, DATEADD('DAY', 1, CURRENT_DATE), 'AFTERNOON', 8, 0),
(1, DATEADD('DAY', 2, CURRENT_DATE), 'MORNING', 10, 0),
(2, DATEADD('DAY', 1, CURRENT_DATE), 'MORNING', 10, 0),
(2, DATEADD('DAY', 3, CURRENT_DATE), 'AFTERNOON', 8, 0),
(3, DATEADD('DAY', 1, CURRENT_DATE), 'MORNING', 8, 0),
(3, DATEADD('DAY', 2, CURRENT_DATE), 'AFTERNOON', 8, 0),
(4, DATEADD('DAY', 1, CURRENT_DATE), 'MORNING', 12, 0),
(4, DATEADD('DAY', 4, CURRENT_DATE), 'MORNING', 12, 0),
(5, DATEADD('DAY', 1, CURRENT_DATE), 'AFTERNOON', 10, 0),
(6, DATEADD('DAY', 2, CURRENT_DATE), 'MORNING', 10, 0),
(7, DATEADD('DAY', 1, CURRENT_DATE), 'MORNING', 15, 0),
(7, DATEADD('DAY', 3, CURRENT_DATE), 'AFTERNOON', 15, 0);
