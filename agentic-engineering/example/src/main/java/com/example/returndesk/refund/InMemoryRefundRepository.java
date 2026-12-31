package com.example.returndesk.refund;

import java.util.HashMap;
import java.util.Map;

public class InMemoryRefundRepository implements RefundRepository {

    private final Map<String, Refund> refunds = new HashMap<>();

    @Override
    public boolean existsByOrderId(String orderId) {
        return refunds.containsKey(orderId);
    }

    @Override
    public void save(Refund refund) {
        refunds.put(refund.orderId(), refund);
    }

    public int count() {
        return refunds.size();
    }
}
