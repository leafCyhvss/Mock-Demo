package com.example.onsite.model;

public class OrderRequest {
    private String orgId;
    private String region;
    private int page;
    private int pageSize;

    public String getOrgId() { return orgId; }
    public void setOrgId(String orgId) { this.orgId = orgId; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }

    public int getPageSize() { return pageSize; }
    public void setPageSize(int pageSize) { this.pageSize = pageSize; }
}