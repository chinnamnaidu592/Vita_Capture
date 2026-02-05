package com.example.vitacapture.models;

import java.util.List;
import java.util.Objects;

public class ItemDescModel {
    private String[] pros;
    private String[] cons;
    private String[] avoid;

    public ItemDescModel(String[] pros, String[] cons, String[] avoid) {
        this.pros = pros;
        this.cons = cons;
        this.avoid = avoid;
    }

    public ItemDescModel() {
    }

    public String[] getPros() {
        return pros;
    }

    public void setPros(String[] pros) {
        this.pros = pros;
    }

    public String[] getCons() {
        return cons;
    }

    public void setCons(String[] cons) {
        this.cons = cons;
    }

    public String[] getAvoid() {
        return avoid;
    }

    public void setAvoid(String[] avoid) {
        this.avoid = avoid;
    }
}
