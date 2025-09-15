package com.daniel.core.spring_app_core.auth.dtos;

import java.util.Date;

public class UserRegisteredDto {
    private Date ocurredOn;
    private String eventname;
    private String userId;
    private String name;
    private String email;

    public UserRegisteredDto(Date ocurredOn, String eventname, String userId, String name, String email) {
        this.ocurredOn = ocurredOn;
        this.eventname = eventname;
        this.userId = userId;
        this.name = name;
        this.email = email;
    }
    
    public UserRegisteredDto() {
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "UserRegisteredDto [ocurredOn: " + ocurredOn + ", eventname: " + eventname + ", userId: " + userId
                + ", name: " + name + ", email: " + email + "]";
    }

}
