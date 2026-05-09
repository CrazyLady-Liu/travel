CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `username` VARCHAR(50) UNIQUE NOT NULL,
    `password` VARCHAR(255) NOT NULL,
    `phone` VARCHAR(20),
    `address` VARCHAR(255),
    `role` VARCHAR(20) NOT NULL DEFAULT 'USER',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS `toy_order` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `order_no` VARCHAR(50) UNIQUE NOT NULL,
    `toy_name` VARCHAR(100) NOT NULL,
    `toy_type` VARCHAR(50) NOT NULL,
    `toy_condition` VARCHAR(50) NOT NULL,
    `toy_age` INT,
    `quantity` INT DEFAULT 1,
    `description` TEXT,
    `estimated_price` DECIMAL(10, 2),
    `final_price` DECIMAL(10, 2),
    `status` VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    `pickup_address` VARCHAR(255),
    `pickup_time` DATETIME,
    `contact_name` VARCHAR(50),
    `contact_phone` VARCHAR(20),
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`)
);

CREATE TABLE IF NOT EXISTS `message` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `title` VARCHAR(200) NOT NULL,
    `content` TEXT NOT NULL,
    `is_read` BOOLEAN DEFAULT FALSE,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`)
);
