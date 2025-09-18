package com.ujiuye.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


public class RecommendType {
    private int id;
    private String name;
    private boolean isrecommend;

    public RecommendType() {
    }

    public RecommendType(int id, String name, boolean isrecommend) {
        this.id = id;
        this.name = name;
        this.isrecommend = isrecommend;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isIsrecommend() {
        return isrecommend;
    }

    public void setIsrecommend(boolean isrecommend) {
        this.isrecommend = isrecommend;
    }

    @Override
    public String toString() {
        return "RecommendType{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", isrecommend=" + isrecommend +
                '}';
    }
}
