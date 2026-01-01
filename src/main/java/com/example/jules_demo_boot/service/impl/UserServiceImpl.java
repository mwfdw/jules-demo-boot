package com.example.jules_demo_boot.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.jules_demo_boot.entity.User;
import com.example.jules_demo_boot.mapper.UserMapper;
import com.example.jules_demo_boot.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
}
