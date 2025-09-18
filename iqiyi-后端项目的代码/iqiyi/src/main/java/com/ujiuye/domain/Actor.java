package com.ujiuye.domain;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;
import java.util.List;

public class Actor {
    private int id;
    private String name;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date birthday;
    private String sex;
    private String description;
    private String pic;
    // 存储的是区域的id,使用逗号连接两个id,比如: "1,3,4"
    private String regionsStr;

    // 定于区域的属性:
    private List<Region> regions;

    public Actor() {
    }

    public Actor(int id, String name, Date birthday, String sex, String description, String pic, String regionsStr, List<Region> regions) {
        this.id = id;
        this.name = name;
        this.birthday = birthday;
        this.sex = sex;
        this.description = description;
        this.pic = pic;
        this.regionsStr = regionsStr;
        this.regions = regions;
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

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPic() {
        return pic;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public List<Region> getRegions() {
        return regions;
    }

    public void setRegions(List<Region> regions) {
        this.regions = regions;
    }

    public String getRegionsStr() {
        return regionsStr;
    }

    public void setRegionsStr(String regionsStr) {
        this.regionsStr = regionsStr;
    }

    @Override
    public String toString() {
        return "Actor{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", birthday=" + birthday +
                ", sex='" + sex + '\'' +
                ", description='" + description + '\'' +
                ", pic='" + pic + '\'' +
                ", regions=" + regions +
                '}';
    }
}
