package com.example.returndesk.refund;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.returndesk.order.Order;
import com.example.returndesk.order.OrderStatus;
import com.example.returndesk.reason.ReturnReason;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class RefundPolicyTest {

    private final RefundPolicy policy = new RefundPolicy();
    private final Order order = new Order(
            "ORD-1001", 30_000, OrderStatus.DELIVERED, LocalDate.of(2026, 12, 1));

    @Test
    void changeOfMindDeductsShippingFee() {
        RefundQuote quote = policy.quote(
                order, ReturnReason.CHANGE_OF_MIND, LocalDate.of(2026, 12, 4));

        assertEquals(new RefundQuote(27_000, 3_000), quote);
    }

    @Test
    void changeOfMindIsRejectedAfterPeriod() {
        RefundNotAllowedException e = assertThrows(
                RefundNotAllowedException.class,
                () -> policy.quote(
                        order, ReturnReason.CHANGE_OF_MIND, LocalDate.of(2026, 12, 11)));

        assertEquals("PERIOD_EXPIRED", e.code());
    }

    @Test
    void lastDayIsAccepted() {
        RefundQuote quote = policy.quote(
                order, ReturnReason.CHANGE_OF_MIND, LocalDate.of(2026, 12, 8));

        assertEquals(new RefundQuote(27_000, 3_000), quote);
    }

    @Test
    void feeNeverExceedsPaidAmount() {
        Order socks = new Order(
                "ORD-1002", 2_000, OrderStatus.DELIVERED, LocalDate.of(2026, 12, 1));

        RefundQuote quote = policy.quote(
                socks, ReturnReason.CHANGE_OF_MIND, LocalDate.of(2026, 12, 4));

        assertEquals(new RefundQuote(0, 2_000), quote);
    }
}
