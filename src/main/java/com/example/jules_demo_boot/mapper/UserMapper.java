package com.example.jules_demo_boot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.jules_demo_boot.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
