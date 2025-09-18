package com.ujiuye.domain;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

public class MoviePlayCount {
    private int id;
    private int movieid;
    private String moviename;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date playdate;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMovieid() {
        return movieid;
    }

    public void setMovieid(int movieid) {
        this.movieid = movieid;
    }

    public String getMoviename() {
        return moviename;
    }

    public void setMoviename(String moviename) {
        this.moviename = moviename;
    }

    public Date getPlaydate() {
        return playdate;
    }

    public void setPlaydate(Date playdate) {
        this.playdate = playdate;
    }

    @Override
    public String toString() {
        return "MoviePlayConunt{" +
                "id=" + id +
                ", movieid=" + movieid +
                ", moviename='" + moviename + '\'' +
                ", playdate=" + playdate +
                '}';
    }
}
