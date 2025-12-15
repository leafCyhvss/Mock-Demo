package com.example.spendanalyzer.service;

import java.util.Arrays;
import java.util.List;

public class OrganizationService {

    public List<String> getMergedOrgIds(String orgId) {
        // mock downstream call
        return Arrays.asList(orgId, orgId + "_A", orgId + "_B");
    }
}