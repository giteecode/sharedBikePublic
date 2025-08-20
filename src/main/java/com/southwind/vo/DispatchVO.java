package com.southwind.vo;

import com.southwind.entity.Dispatch;
import lombok.Data;


public class DispatchVO extends Dispatch {
    private String username;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
