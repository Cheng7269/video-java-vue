package com.ujiuye.dao;

import com.ujiuye.domain.Movie;
import com.ujiuye.domain.MovieAndActor;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface IMovieAndActorMapper {

    public void save(MovieAndActor maa);

    public List findByMovieId(int movieId);

    public void deleteByMovieId(int movieId);

    public void deleteByActorId(int actorId);
}
