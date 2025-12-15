package com.example.onsite.dao;

import com.example.onsite.model.OrderRequest;
import com.example.onsite.util.SqlBuilder;

public class OrderDao {

    private final SqlBuilder sqlBuilder = new SqlBuilder();

    public String buildQuery(OrderRequest request) {
        return sqlBuilder.buildWhereClause(request)
            + sqlBuilder.buildPagination(request);
    }
}