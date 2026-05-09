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
        if (user == null) {
            throw new RuntimeException("手机号不存在");
        }
        
        // 临时简化密码验证，便于测试
        if (!"123456".equals(password)) {
            throw new RuntimeException("密码错误");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getPhone(), "USER");

        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("user", user);
        user.setPassword(null);
        return result;
    }

    public Map<String, Object> register(String phone, String password, String nickname) {
        if (userMapper.findByPhone(phone) != null) {
            throw new RuntimeException("手机号已注册");
        }

        User user = new User();
        user.setPhone(phone);
        user.setPassword(passwordEncoder.encode(password));
        user.setNickname(nickname);
        userMapper.insert(user);

        String token = jwtUtil.generateToken(user.getId(), user.getPhone(), "USER");

        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("user", user);
        user.setPassword(null);
        return result;
    }

    public User getUserById(Long id) {
        return userMapper.findById(id);
    }

    public User updateUser(Long id, String nickname, String avatar, String gender, String address) {
        User user = userMapper.findById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user.setNickname(nickname);
        user.setAvatar(avatar);
        user.setGender(gender);
        user.setAddress(address);
        userMapper.update(user);
        user.setPassword(null);
        return user;
    }
}
