package com.southwind.vo;

import com.southwind.entity.Appeal;
import lombok.Data;

import java.util.Date;


public class AppealVO extends Appeal {
    private String username;
    private String cause;
    private Date violationTime;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCause() {
        return cause;
    }

    public void setCause(String cause) {
        this.cause = cause;
    }

    public Date getViolationTime() {
        return violationTime;
    }

    public void setViolationTime(Date violationTime) {
        this.violationTime = violationTime;
    }
}
