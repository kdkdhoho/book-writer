package com.example.returndesk.refund;
import com.example.returndesk.order.Order; import com.example.returndesk.reason.ReturnReason; import java.time.LocalDate;
public class RefundService {
    private final RefundRepository repository; private final RefundPolicy policy;
    public RefundService(RefundRepository repository, RefundPolicy policy) { this.repository = repository; this.policy = policy; }
    public Refund request(Order order, ReturnReason reason, LocalDate requestedOn) {
        if (repository.existsByOrderId(order.orderId())) throw new RefundNotAllowedException("ALREADY_REFUNDED");
        RefundQuote q = policy.quote(order, reason, requestedOn);
        Refund r = new Refund(order.orderId(), q.refundAmount(), reason, requestedOn);
        repository.save(r); return r;
    }
}
