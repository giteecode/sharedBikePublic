package com.southwind.vo;

import com.southwind.entity.Fault;
import lombok.Data;


public class FaultVO extends Fault {
    private String username;
    private String number;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
