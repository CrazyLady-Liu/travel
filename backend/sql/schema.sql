CREATE DATABASE IF NOT EXISTS reimbursement_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE reimbursement_db;

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    employee_no VARCHAR(50) NOT NULL UNIQUE COMMENT '工号',
    name VARCHAR(100) NOT NULL COMMENT '姓名',
    phone VARCHAR(20) NOT NULL UNIQUE COMMENT '手机号',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    department VARCHAR(100) COMMENT '部门',
    position VARCHAR(100) COMMENT '职位',
    role VARCHAR(50) DEFAULT 'EMPLOYEE' COMMENT '角色：EMPLOYEE/APPROVER/FINANCE',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_employee_no (employee_no),
    INDEX idx_phone (phone)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 加班记录表
CREATE TABLE IF NOT EXISTS overtime_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '加班记录ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    overtime_date DATE NOT NULL COMMENT '加班日期',
    start_time TIME NOT NULL COMMENT '开始时间',
    end_time TIME NOT NULL COMMENT '结束时间',
    duration DECIMAL(4,2) NOT NULL COMMENT '加班时长(小时)',
    reason TEXT COMMENT '加班原因',
    status VARCHAR(50) DEFAULT 'PENDING' COMMENT '状态：PENDING/APPROVED/REJECTED',
    approver_id BIGINT COMMENT '审批人ID',
    approval_time DATETIME COMMENT '审批时间',
    rejection_reason TEXT COMMENT '驳回理由',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_user_id (user_id),
    INDEX idx_status (status),
    INDEX idx_overtime_date (overtime_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='加班记录表';

-- 报销申请表
CREATE TABLE IF NOT EXISTS reimbursement_application (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '报销申请ID',
    application_no VARCHAR(100) NOT NULL UNIQUE COMMENT '报销单号',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    overtime_record_id BIGINT NOT NULL COMMENT '关联的加班记录ID',
    taxi_company VARCHAR(255) COMMENT '出租车公司',
    taxi_no VARCHAR(100) COMMENT '车牌号',
    start_location VARCHAR(255) COMMENT '起点',
    end_location VARCHAR(255) COMMENT '终点',
    travel_time DATETIME COMMENT '乘车时间',
    amount DECIMAL(10,2) NOT NULL COMMENT '报销金额',
    receipt_urls TEXT COMMENT '凭证图片URL，多个用逗号分隔',
    remark TEXT COMMENT '备注',
    status VARCHAR(50) DEFAULT 'PENDING' COMMENT '状态：PENDING/DEPARTMENT_APPROVED/FINANCE_APPROVED/REJECTED/CANCELLED',
    current_step VARCHAR(50) DEFAULT 'DEPARTMENT' COMMENT '当前审批环节：DEPARTMENT/FINANCE',
    department_approver_id BIGINT COMMENT '部门审批人ID',
    department_approval_time DATETIME COMMENT '部门审批时间',
    department_rejection_reason TEXT COMMENT '部门驳回理由',
    finance_approver_id BIGINT COMMENT '财务审批人ID',
    finance_approval_time DATETIME COMMENT '财务审批时间',
    finance_rejection_reason TEXT COMMENT '财务驳回理由',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_user_id (user_id),
    INDEX idx_status (status),
    INDEX idx_application_no (application_no),
    INDEX idx_overtime_record_id (overtime_record_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='报销申请表';

-- 审批记录表
CREATE TABLE IF NOT EXISTS approval_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '审批记录ID',
    application_id BIGINT NOT NULL COMMENT '报销申请ID',
    approver_id BIGINT NOT NULL COMMENT '审批人ID',
    approver_name VARCHAR(100) COMMENT '审批人姓名',
    approval_type VARCHAR(50) NOT NULL COMMENT '审批类型：DEPARTMENT/FINANCE',
    action VARCHAR(50) NOT NULL COMMENT '操作：APPROVE/REJECT',
    comment TEXT COMMENT '审批意见',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_application_id (application_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批记录表';

-- 通知表
CREATE TABLE IF NOT EXISTS notification (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '通知ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    title VARCHAR(255) NOT NULL COMMENT '通知标题',
    content TEXT NOT NULL COMMENT '通知内容',
    type VARCHAR(50) NOT NULL COMMENT '通知类型：OVERTIME_APPROVED/REIMBURSEMENT_STATUS',
    is_read TINYINT(1) DEFAULT 0 COMMENT '是否已读',
    related_id BIGINT COMMENT '关联ID',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_id (user_id),
    INDEX idx_is_read (is_read)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='通知表';

-- 插入测试数据
INSERT INTO sys_user (employee_no, name, phone, password, department, position, role) VALUES
('001', '张三', '13800138001', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '技术部', '开发工程师', 'EMPLOYEE'),
('002', '李四', '13800138002', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '财务部', '财务专员', 'FINANCE'),
('003', '王五', '13800138003', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '技术部', '部门经理', 'APPROVER');

-- 注意：上面的密码是BCrypt加密后的 "123456"
