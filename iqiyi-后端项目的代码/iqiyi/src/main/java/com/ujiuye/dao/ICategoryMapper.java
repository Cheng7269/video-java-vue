package com.ujiuye.dao;

import com.ujiuye.domain.Category;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ICategoryMapper {
    public List<Category> findAll();
}
