package com.ujiuye.dto;

public class MoviePlayCountDto {
    long todayPlays ;
    long totalPlays;

    MostPopularMovieDto mostPopularMovieDto;

    public long getTodayPlays() {
        return todayPlays;
    }

    public void setTodayPlays(long todayPlays) {
        this.todayPlays = todayPlays;
    }

    public long getTotalPlays() {
        return totalPlays;
    }

    public void setTotalPlays(long totalPlays) {
        this.totalPlays = totalPlays;
    }

    public MostPopularMovieDto getMostPopularMovieDto() {
        return mostPopularMovieDto;
    }

    public void setMostPopularMovieDto(MostPopularMovieDto mostPopularMovieDto) {
        this.mostPopularMovieDto = mostPopularMovieDto;
    }
}
