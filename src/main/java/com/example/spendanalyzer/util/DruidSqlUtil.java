package com.example.spendanalyzer.util;

import com.example.spendanalyzer.enums.DruidDimension;
import com.example.spendanalyzer.model.ReportRequest;

import java.util.StringJoiner;

public class DruidSqlUtil {

    public String generateWhereClause(ReportRequest request) {
        if (request.getOrgIdList() != null && !request.getOrgIdList().isEmpty()) {
            StringJoiner joiner = new StringJoiner(", ", "(", ")");
            for (String id : request.getOrgIdList()) {
                joiner.add("\"" + id + "\"");
            }
            return "WHERE " + DruidDimension.ORG_ID.getValue() + " IN " + joiner;
        }
        return "WHERE " + DruidDimension.ORG_ID.getValue() + " = \"" + request.getOrgId() + "\"";
    }
}