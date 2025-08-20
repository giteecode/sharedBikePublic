package com.southwind.vo;

import com.southwind.entity.Bike;
import lombok.Data;


public class BikeVO extends Bike {
    private String area;

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
