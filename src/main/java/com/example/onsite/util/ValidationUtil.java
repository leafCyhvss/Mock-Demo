package com.example.onsite.util;

import com.example.onsite.model.OrderRequest;

public class ValidationUtil {

    public static void validate(OrderRequest request) {
        if (request.getOrgId() == null) {
            throw new IllegalArgumentException("orgId required");
        }
        if (request.getPageSize() <= 0) {
            request.setPageSize(50);
        }
    }
}