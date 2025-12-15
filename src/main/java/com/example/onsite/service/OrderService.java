package com.example.onsite.service;

import com.example.onsite.context.RequestContext;
import com.example.onsite.dao.OrderDao;
import com.example.onsite.model.OrderRequest;
import com.example.onsite.model.OrderResponse;
import com.example.onsite.util.ValidationUtil;

public class OrderService {

    private final OrderDao orderDao = new OrderDao();

    public OrderResponse process(RequestContext ctx, OrderRequest request) {
        ValidationUtil.validate(request);
        String sql = orderDao.buildQuery(request);
        return new OrderResponse(sql);
    }
}