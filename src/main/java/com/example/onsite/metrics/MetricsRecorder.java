package com.example.onsite.metrics;

import com.example.onsite.context.RequestContext;

public class MetricsRecorder {

    public void recordRequest(RequestContext ctx) {
        // mock metrics
        System.out.println("metric: request from " + ctx.getUserId());
    }
}