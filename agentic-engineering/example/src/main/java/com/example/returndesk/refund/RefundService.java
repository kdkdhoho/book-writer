package com.example.returndesk.refund;

import com.example.returndesk.order.Order;
import com.example.returndesk.reason.ReturnReason;
import java.time.LocalDate;

public class RefundService {

    private final RefundRepository repository;
    private final RefundPolicy policy;

    public RefundService(RefundRepository repository, RefundPolicy policy) {
        this.repository = repository;
        this.policy = policy;
    }

    public Refund request(Order order, ReturnReason reason, LocalDate requestedOn) {
        if (repository.existsByOrderId(order.orderId())) {
            throw new RefundNotAllowedException("ALREADY_REFUNDED");
        }
        RefundQuote quote = policy.quote(order, reason, requestedOn);
        Refund refund = new Refund(order.orderId(), quote.refundAmount(), reason, requestedOn);
        repository.save(refund);
        return refund;
    }
}
