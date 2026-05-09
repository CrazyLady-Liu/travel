package com.example.reimbursement.service;

import com.example.reimbursement.entity.User;
import com.example.reimbursement.mapper.UserMapper;
import com.example.reimbursement.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public Map<String, Object> login(String phone, String password) {
        User user = userMapper.findByPhone(phone);
        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("手机号或密码错误");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getPhone(), user.getRole());

        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("user", user);
        user.setPassword(null);
        return result;
    }

    public Map<String, Object> register(String phone, String password, String name, String idCard) {
        if (userMapper.findByPhone(phone) != null) {
            throw new RuntimeException("手机号已注册");
        }

        User user = new User();
        user.setPhone(phone);
        user.setPassword(passwordEncoder.encode(password));
        user.setName(name);
        user.setIdCard(idCard);
        user.setRole("USER");
        userMapper.insert(user);

        String token = jwtUtil.generateToken(user.getId(), user.getPhone(), user.getRole());

        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("user", user);
        user.setPassword(null);
        return result;
    }

    public User getUserById(Long id) {
        return userMapper.findById(id);
    }

    public User updateUser(Long id, String name, String idCard) {
        User user = userMapper.findById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user.setName(name);
        user.setIdCard(idCard);
        userMapper.update(user);
        user.setPassword(null);
        return user;
    }
}
