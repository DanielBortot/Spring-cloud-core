package com.daniel.core.spring_app_core.user.dtos;

import java.util.Date;

public class UserNameUpdatedDto {
    private Date ocurredOn;
    private String eventname;
    private String userId;
    private String name;

    public UserNameUpdatedDto(Date ocurredOn, String eventname, String userId, String name) {
        this.ocurredOn = ocurredOn;
        this.eventname = eventname;
        this.userId = userId;
        this.name = name;
    }
    
    public UserNameUpdatedDto() {
    }

    public Date getOcurredOn() {
        return ocurredOn;
    }

    public void setOcurredOn(Date ocurredOn) {
        this.ocurredOn = ocurredOn;
    }

    public String getEventname() {
        return eventname;
    }

    public void setEventname(String eventname) {
        this.eventname = eventname;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "UserNameUpdatedDto [ocurredOn: " + ocurredOn + ", eventname: " + eventname + ", userId: " + userId
                + ", name: " + name + "]";
    }
}
