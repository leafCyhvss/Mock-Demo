package com.example.onsite.model;

public class OrderResponse {
    private final String sql;

    public OrderResponse(String sql) {
        this.sql = sql;
    }

    public String getSql() {
        return sql;
    }
}