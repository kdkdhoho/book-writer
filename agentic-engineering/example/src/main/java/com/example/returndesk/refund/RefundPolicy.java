package com.example.returndesk.refund;

import com.example.returndesk.order.Order;
import com.example.returndesk.order.OrderStatus;
import com.example.returndesk.reason.ReturnReason;
import java.time.LocalDate;

public class RefundPolicy {

    static final int RETURN_SHIPPING_FEE = 3_000;
    static final int CHANGE_OF_MIND_DAYS = 7;

    public RefundQuote quote(Order order, ReturnReason reason, LocalDate requestedOn) {
        if (order.status() != OrderStatus.DELIVERED) {
            throw new RefundNotAllowedException("NOT_DELIVERED");
        }
        if (reason == ReturnReason.UNKNOWN) {
            throw new RefundNotAllowedException("REASON_REQUIRED");
        }
        if (reason != ReturnReason.CHANGE_OF_MIND) {
            return new RefundQuote(order.paidAmount(), 0);
        }
        if (requestedOn.isAfter(order.deliveredOn().plusDays(CHANGE_OF_MIND_DAYS))) {
            throw new RefundNotAllowedException("PERIOD_EXPIRED");
        }
        int fee = Math.min(RETURN_SHIPPING_FEE, order.paidAmount());
        return new RefundQuote(order.paidAmount() - fee, fee);
    }
}
