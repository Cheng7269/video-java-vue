package com.ujiuye.service;

import com.ujiuye.domain.MoviePlayCount;

import java.util.List;

public interface IMoviePlayCountService {

    // 查询播放列表
    List<MoviePlayCount> countAll();


}
