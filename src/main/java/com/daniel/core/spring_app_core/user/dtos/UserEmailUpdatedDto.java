package com.daniel.core.spring_app_core.user.dtos;

import java.util.Date;

public class UserEmailUpdatedDto {
    private Date ocurredOn;
    private String eventname;
    private String userId;
    private String email;

    public UserEmailUpdatedDto(Date ocurredOn, String eventname, String userId, String email) {
        this.ocurredOn = ocurredOn;
        this.eventname = eventname;
        this.userId = userId;
        this.email = email;
    }
    
    public UserEmailUpdatedDto() {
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "UserEmailUpdatedDto [ocurredOn: " + ocurredOn + ", eventname: " + eventname + ", userId: " + userId
                + ", email: " + email + "]";
    }
}
