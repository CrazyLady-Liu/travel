package com.example.reimbursement.service;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.User;
import com.example.reimbursement.mapper.UserMapper;
import com.example.reimbursement.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;

    public Result<Map<String, Object>> login(String account, String code) {
        User user;
        if (account.matches("^1[3-9]\\d{9}$")) {
            user = userMapper.selectByPhone(account);
        } else {
            user = userMapper.selectByEmployeeNo(account);
        }

        if (user == null) {
            return Result.error("用户不存在");
        }

        if (code == null || code.isEmpty() || !code.matches("^\\d{6}$")) {
            return Result.error("验证码错误");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getName());

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", getUserInfoWithoutPassword(user));

        return Result.success("登录成功", data);
    }

    public Result<String> sendCode(String phone) {
        return Result.success("验证码已发送（测试环境使用任意6位数字）");
    }

    public Result<User> getUserInfo(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(getUserInfoWithoutPassword(user));
    }

    private User getUserInfoWithoutPassword(User user) {
        User safeUser = new User();
        safeUser.setId(user.getId());
        safeUser.setEmployeeNo(user.getEmployeeNo());
        safeUser.setName(user.getName());
        safeUser.setPhone(user.getPhone());
        safeUser.setDepartment(user.getDepartment());
        safeUser.setPosition(user.getPosition());
        safeUser.setRole(user.getRole());
        safeUser.setCreatedAt(user.getCreatedAt());
        safeUser.setUpdatedAt(user.getUpdatedAt());
        return safeUser;
    }
}
