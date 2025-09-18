package com.ujiuye.dao;

import com.ujiuye.domain.MoviePlayCount;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface IMoviePlayCountMapper {
    // 查询播放列表
    public List<MoviePlayCount> countAll();
}
