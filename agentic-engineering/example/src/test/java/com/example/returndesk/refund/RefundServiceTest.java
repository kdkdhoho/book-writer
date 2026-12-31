package com.example.returndesk.refund;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.returndesk.order.Order;
import com.example.returndesk.order.OrderStatus;
import com.example.returndesk.reason.ReturnReason;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class RefundServiceTest {

    @Test
    void secondRefundIsRejected() {
        InMemoryRefundRepository repository = new InMemoryRefundRepository();
        RefundService service = new RefundService(repository, new RefundPolicy());
        LocalDate deliveredOn = LocalDate.of(2026, 12, 1);
        Order order = new Order("ORD-1001", 30_000, OrderStatus.DELIVERED, deliveredOn);
        service.request(order, ReturnReason.DEFECTIVE, deliveredOn);

        RefundNotAllowedException e = assertThrows(
                RefundNotAllowedException.class,
                () -> service.request(order, ReturnReason.DEFECTIVE, deliveredOn));

        assertEquals("ALREADY_REFUNDED", e.code());
        assertEquals(1, repository.count());
    }
}
