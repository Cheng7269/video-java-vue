package com.ujiuye.domain;

public class ActorAndRegion {
    private int aid;
    private int rid;

    public ActorAndRegion() {
    }

    public ActorAndRegion(int aid, int rid) {
        this.aid = aid;
        this.rid = rid;
    }

    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public int getRid() {
        return rid;
    }

    public void setRid(int rid) {
        this.rid = rid;
    }

    @Override
    public String toString() {
        return "ActorAndRegion{" +
                "aid=" + aid +
                ", rid=" + rid +
                '}';
    }
}
