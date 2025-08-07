package com.redbus.Auth_Service.dtos;

import java.util.Set;

public class AuthResponse {
    private String tokenOrMessage;

    public AuthResponse(String tokenOrMessage) {
        this.tokenOrMessage = tokenOrMessage;
    }

    public String getTokenOrMessage() {
        return tokenOrMessage;
    }

    public void setTokenOrMessage(String tokenOrMessage) {
        this.tokenOrMessage = tokenOrMessage;
    }
}
