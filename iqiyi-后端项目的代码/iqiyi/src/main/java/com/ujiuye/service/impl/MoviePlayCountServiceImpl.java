package com.ujiuye.service.impl;

import com.ujiuye.dao.IMoviePlayCountMapper;
import com.ujiuye.domain.MoviePlayCount;
import com.ujiuye.service.IMoviePlayCountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MoviePlayCountServiceImpl implements IMoviePlayCountService {

    @Autowired
    private IMoviePlayCountMapper moviePlayCountMapper;


    @Override
    public List<MoviePlayCount> countAll() {
        return moviePlayCountMapper.countAll();
    }
}
