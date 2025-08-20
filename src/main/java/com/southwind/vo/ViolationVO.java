package com.southwind.vo;

import com.southwind.entity.Violation;
import lombok.Data;


public class ViolationVO extends Violation {
    private String username;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
