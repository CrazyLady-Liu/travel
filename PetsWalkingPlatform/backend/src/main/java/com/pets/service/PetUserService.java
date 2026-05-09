package com.pets.service;

import com.pets.dto.LoginReq;
import com.pets.dto.LoginRes;
import com.pets.entity.PetUser;
import com.pets.mapper.PetUserMapper;
import com.pets.util.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class PetUserService {

    private final PetUserMapper userMapper;
    private final JwtUtil jwtUtil;

    public PetUserService(PetUserMapper userMapper, JwtUtil jwtUtil) {
        this.userMapper = userMapper;
        this.jwtUtil = jwtUtil;
    }

    public LoginRes login(LoginReq req) {
        PetUser user = userMapper.findByPhone(req.getPhone());
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        if (!"123456".equals(req.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getPhone());

        LoginRes.UserInfo userInfo = new LoginRes.UserInfo(
                user.getId(), user.getPhone(), user.getNickname(), user.getAvatar(),
                user.getGender(), user.getAddress(), user.getBio(),
                user.getRating() != null ? user.getRating().doubleValue() : 0.0,
                user.getOrderCount()
        );

        return new LoginRes(token, userInfo);
    }

    public LoginRes register(LoginReq req, String nickname) {
        if (userMapper.findByPhone(req.getPhone()) != null) {
            throw new RuntimeException("手机号已注册");
        }

        PetUser user = new PetUser();
        user.setPhone(req.getPhone());
        user.setPassword(req.getPassword());
        user.setNickname(nickname);
        userMapper.insert(user);

        String token = jwtUtil.generateToken(user.getId(), user.getPhone());

        LoginRes.UserInfo userInfo = new LoginRes.UserInfo(
                user.getId(), user.getPhone(), user.getNickname(), null,
                null, null, null, 5.0, 0
        );

        return new LoginRes(token, userInfo);
    }

    public PetUser getUserById(Long id) {
        PetUser user = userMapper.findById(id);
        user.setPassword(null);
        return user;
    }

    public PetUser updateUser(Long id, PetUser user) {
        user.setId(id);
        userMapper.update(user);
        return userMapper.findById(id);
    }
}
