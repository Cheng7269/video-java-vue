package com.ujiuye.service;

import com.ujiuye.domain.Movie;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;


public interface IMovieService {
    public List<Movie> findAll();
    public void save(Movie movie);

    Movie findById(int movieId);

    void deleteMovie(int movieId);

    void update(Movie movie);

    List<Movie> recommendMovieList(int movieId);
}
