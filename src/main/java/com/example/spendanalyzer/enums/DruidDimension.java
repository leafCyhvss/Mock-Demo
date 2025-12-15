package com.example.spendanalyzer.enums;

public enum DruidDimension {
    ORG_ID("organization_id"),
    ORG_ID_LIST("organization_id_list"),
    CUSTOMER_ID("customer_id");

    private final String value;

    DruidDimension(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}