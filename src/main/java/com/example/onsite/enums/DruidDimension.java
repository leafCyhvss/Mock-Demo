package com.example.onsite.enums;

public enum DruidDimension {
    ORG_ID("organization_id"),
    REGION("region"),
    CREATED_DATE("created_date");

    private final String value;

    DruidDimension(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}