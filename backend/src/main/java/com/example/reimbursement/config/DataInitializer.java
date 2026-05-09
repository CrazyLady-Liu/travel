package com.example.reimbursement.config;

import com.example.reimbursement.entity.User;
import com.example.reimbursement.mapper.UserMapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserMapper userMapper;

    @Override
    public void run(String... args) {
        try {
            System.out.println("=== 开始初始化测试数据 ===");
            
            // 检查用户是否已存在
            if (userMapper.selectByEmployeeNo("001") == null) {
                User user1 = new User();
                user1.setEmployeeNo("001");
                user1.setName("张三");
                user1.setPhone("13800138001");
                user1.setPassword("$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH");
                user1.setDepartment("技术部");
                user1.setPosition("开发工程师");
                user1.setRole("EMPLOYEE");
                userMapper.insert(user1);
                System.out.println("用户张三已创建");
            } else {
                System.out.println("用户张三已存在");
            }

            if (userMapper.selectByEmployeeNo("002") == null) {
                User user2 = new User();
                user2.setEmployeeNo("002");
                user2.setName("李四");
                user2.setPhone("13800138002");
                user2.setPassword("$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH");
                user2.setDepartment("财务部");
                user2.setPosition("财务专员");
                user2.setRole("FINANCE");
                userMapper.insert(user2);
                System.out.println("用户李四已创建");
            } else {
                System.out.println("用户李四已存在");
            }

            if (userMapper.selectByEmployeeNo("003") == null) {
                User user3 = new User();
                user3.setEmployeeNo("003");
                user3.setName("王五");
                user3.setPhone("13800138003");
                user3.setPassword("$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH");
                user3.setDepartment("技术部");
                user3.setPosition("部门经理");
                user3.setRole("APPROVER");
                userMapper.insert(user3);
                System.out.println("用户王五已创建");
            } else {
                System.out.println("用户王五已存在");
            }
            
            System.out.println("=== 测试数据初始化完成 ===");
        } catch (Exception e) {
            System.err.println("数据初始化失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
