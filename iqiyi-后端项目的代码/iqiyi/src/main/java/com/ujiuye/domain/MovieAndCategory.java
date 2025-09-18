package com.ujiuye.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


public class MovieAndCategory {

    private int movieid;
    private int categoryid;

    public MovieAndCategory() {
    }

    public MovieAndCategory(int movieid, int categoryid) {
        this.movieid = movieid;
        this.categoryid = categoryid;
    }

    public int getMovieid() {
        return movieid;
    }

    public void setMovieid(int movieid) {
        this.movieid = movieid;
    }

    public int getCategoryid() {
        return categoryid;
    }

    public void setCategoryid(int categoryid) {
        this.categoryid = categoryid;
    }

    @Override
    public String toString() {
        return "MovieAndCategory{" +
                "movieid=" + movieid +
                ", categoryid=" + categoryid +
                '}';
    }
}
