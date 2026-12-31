package com.example.returndesk.refund;

public interface RefundRepository {

    boolean existsByOrderId(String orderId);

    void save(Refund refund);
}
