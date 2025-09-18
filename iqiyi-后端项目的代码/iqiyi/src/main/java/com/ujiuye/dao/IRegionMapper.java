package com.ujiuye.dao;

import com.ujiuye.domain.Region;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface IRegionMapper {

    public List<Region> findAll();
}
