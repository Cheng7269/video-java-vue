package com.ujiuye.dao;

import com.ujiuye.domain.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface IUserMapper {
    void save(User user);

    List<User> findUser(User user);
}
