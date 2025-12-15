package com.example.onsite.context;

import com.example.onsite.enums.UserRole;

public class RequestContext {
    private final UserRole role;
    private final String userId;

    public RequestContext(UserRole role, String userId) {
        this.role = role;
        this.userId = userId;
    }

    public UserRole getRole() {
        return role;
    }

    public String getUserId() {
        return userId;
    }
}