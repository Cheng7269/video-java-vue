package com.ujiuye.domain;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

public class PlayCount {
    private int movie_id;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date pub_date;
}
