package com.example.onsite.service;

import com.example.onsite.context.RequestContext;

public class AuthService {

    public void authorize(RequestContext ctx) {
        if (ctx.getUserId() == null) {
            throw new IllegalArgumentException("Unauthenticated");
        }
    }
}