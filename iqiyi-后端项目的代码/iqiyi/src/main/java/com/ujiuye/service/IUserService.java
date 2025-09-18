package com.ujiuye.service;

import com.ujiuye.domain.User;

import java.util.List;

public interface IUserService {

    // 保存用户
    public void save(User usre);
    // 查询用户
    public List<User> findUser(User user);
}
