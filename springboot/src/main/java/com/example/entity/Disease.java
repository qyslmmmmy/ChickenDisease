package com.example.entity;

import java.awt.*;

public class Disease {
    private Integer id;
    //private Image picture;
    private String name;
    private String decsr;
    private String prevent;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

//    public Image getPicture() {
//        return picture;
//    }

//    public void setPicture(Image picture) {
//        this.picture = picture;
//    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDecsr() {
        return decsr;
    }

    public void setDecsr(String decsr) {
        this.decsr = decsr;
    }

    public String getPrevent() {
        return prevent;
    }

    public void setPrevent(String prevent) {
        this.prevent = prevent;
    }
}
