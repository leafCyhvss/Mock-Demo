package com.example.spendanalyzer.handler;

import com.example.spendanalyzer.model.ReportRequest;
import com.example.spendanalyzer.service.OrganizationService;
import com.example.spendanalyzer.util.DruidSqlUtil;

import java.util.List;

public class ReportHandler {

    private final OrganizationService organizationService = new OrganizationService();
    private final DruidSqlUtil sqlUtil = new DruidSqlUtil();

    public String handle(ReportRequest request) {
        if ("ADMIN".equalsIgnoreCase(request.getRole())) {
            List<String> mergedOrgIds = organizationService.getMergedOrgIds(request.getOrgId());
            request.setOrgIdList(mergedOrgIds);
        }
        return sqlUtil.generateWhereClause(request);
    }
}