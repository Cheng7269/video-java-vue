package com.ujiuye.controller;

import com.ujiuye.domain.MoviePlayCount;
import com.ujiuye.dto.MostPopularMovieDto;
import com.ujiuye.dto.MoviePlayCountDto;
import com.ujiuye.service.IMoviePlayCountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@CrossOrigin
@RequestMapping("movieplayconunt")
public class MoviePlayConuntController {


    @Autowired
    private IMoviePlayCountService moviePlayCountService;



    @GetMapping("/countall")
    public MoviePlayCountDto countall() {

        List<MoviePlayCount> moviePlayCounts = moviePlayCountService.countAll();


        // 1. 当天电影的播放量
        long todayPlays = moviePlayCounts.stream()
                .filter(movie -> isToday(movie.getPlaydate()))
                .count();

        // 2. 全部电影的播放量
        long totalPlays = moviePlayCounts.size();

        // 3. 播放量最多的电影名称及数量
        Map<String, Long> mostPopularMovie = moviePlayCounts.stream()
                .collect(Collectors.groupingBy(MoviePlayCount::getMoviename, Collectors.counting()));

        String mostPopularMovieName = mostPopularMovie.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No movies found");

        System.out.println("当天电影的播放量: " + todayPlays);
        System.out.println("全部电影的播放量: " + totalPlays);
        System.out.println("播放量最多的电影: " + mostPopularMovieName + " (" + mostPopularMovie.get(mostPopularMovieName) + ")");

        MoviePlayCountDto moviePlayCountDto = new MoviePlayCountDto();
        moviePlayCountDto.setTodayPlays(todayPlays);
        moviePlayCountDto.setTotalPlays(totalPlays);

        MostPopularMovieDto mostPopularMovieDto = new MostPopularMovieDto();
        mostPopularMovieDto.setMoviename(mostPopularMovieName);
        mostPopularMovieDto.setTotalPlays(mostPopularMovie.get(mostPopularMovieName));
        moviePlayCountDto.setMostPopularMovieDto(mostPopularMovieDto);

        return moviePlayCountDto;
    }

    private boolean isToday(Date date) {
        // 获取今天的日期
        Date today = new Date();

        // 比较两个日期是否相同
        return date.getDate() == today.getDate() && date.getMonth() == today.getMonth() && date.getYear() == today.getYear();
    }


}
