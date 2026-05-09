package com.example.reimbursement.config;

import com.example.reimbursement.entity.PropertyUser;
import com.example.reimbursement.mapper.PropertyUserMapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private PropertyUserMapper propertyUserMapper;

    @Override
    public void run(String... args) {
        try {
            System.out.println("=== 开始初始化测试数据 ===");
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

            // 先删除旧用户，确保数据正确
            try {
                propertyUserMapper.deleteByUsername("admin");
                propertyUserMapper.deleteByUsername("property1");
            } catch (Exception e) {
                // 忽略删除错误
            }

            PropertyUser admin = new PropertyUser();
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("123456"));
            admin.setName("物业管理员");
            admin.setPhone("13800138000");
            admin.setRole("ADMIN");
            propertyUserMapper.insert(admin);
            System.out.println("管理员创建成功: admin/123456");

            PropertyUser property = new PropertyUser();
            property.setUsername("property1");
            property.setPassword(encoder.encode("123456"));
            property.setName("物业前台");
            property.setPhone("13800138001");
            property.setRole("PROPERTY");
            propertyUserMapper.insert(property);
            System.out.println("物业前台创建成功: property1/123456");

            System.out.println("=== 测试数据初始化完成 ===");
        } catch (Exception e) {
            System.err.println("数据初始化失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
