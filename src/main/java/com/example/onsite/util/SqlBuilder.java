package com.example.onsite.util;

import com.example.onsite.enums.DruidDimension;
import com.example.onsite.model.OrderRequest;

public class SqlBuilder {

    public String buildWhereClause(OrderRequest request) {
        StringBuilder sb = new StringBuilder("WHERE ");
        sb.append(DruidDimension.ORG_ID.getValue())
          .append(" = '")
          .append(request.getOrgId())
          .append("'");

        if (request.getRegion() != null) {
            sb.append(" AND ")
              .append(DruidDimension.REGION.getValue())
              .append(" = '")
              .append(request.getRegion())
              .append("'");
        }
        return sb.toString();
    }

    public String buildPagination(OrderRequest request) {
        return " LIMIT " + request.getPageSize()
            + " OFFSET " + (request.getPage() * request.getPageSize());
    }
}