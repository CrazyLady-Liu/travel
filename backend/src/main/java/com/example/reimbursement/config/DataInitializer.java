package com.example.reimbursement.config;

import com.example.reimbursement.entity.User;
import com.example.reimbursement.mapper.UserMapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserMapper userMapper;

    @Override
    public void run(String... args) {
        try {
            System.out.println("=== 开始初始化测试数据 ===");
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

            if (userMapper.selectByUsername("user") == null) {
                User user = new User();
                user.setUsername("user");
                user.setPassword(encoder.encode("123456"));
                user.setPhone("13800138000");
                user.setAddress("北京市朝阳区xxx街道");
                user.setRole("USER");
                userMapper.insert(user);
                System.out.println("普通用户创建成功: user/123456");
            } else {
                System.out.println("普通用户已存在");
            }

            if (userMapper.selectByUsername("admin") == null) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setPhone("13900139000");
                admin.setAddress("管理员地址");
                admin.setRole("ADMIN");
                userMapper.insert(admin);
                System.out.println("管理员创建成功: admin/admin123");
            } else {
                System.out.println("管理员已存在");
            }

            System.out.println("=== 测试数据初始化完成 ===");
        } catch (Exception e) {
            System.err.println("数据初始化失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
