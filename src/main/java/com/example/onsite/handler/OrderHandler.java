package com.example.onsite.handler;

import com.example.onsite.context.RequestContext;
import com.example.onsite.model.OrderRequest;
import com.example.onsite.model.OrderResponse;
import com.example.onsite.service.AuthService;
import com.example.onsite.service.OrderService;
import com.example.onsite.metrics.MetricsRecorder;

public class OrderHandler {

    private final AuthService authService = new AuthService();
    private final OrderService orderService = new OrderService();
    private final MetricsRecorder metrics = new MetricsRecorder();

    public OrderResponse handle(RequestContext ctx, OrderRequest request) {
        authService.authorize(ctx);
        metrics.recordRequest(ctx);

        return orderService.process(ctx, request);
    }
}