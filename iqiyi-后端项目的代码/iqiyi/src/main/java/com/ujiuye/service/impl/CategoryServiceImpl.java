package com.ujiuye.service.impl;

import com.ujiuye.dao.ICategoryMapper;
import com.ujiuye.domain.Category;
import com.ujiuye.service.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements ICategoryService {

    @Autowired
    private ICategoryMapper categoryMapper;

    @Override
    public List<Category> findALl() {
        return categoryMapper.findAll();
    }
}
