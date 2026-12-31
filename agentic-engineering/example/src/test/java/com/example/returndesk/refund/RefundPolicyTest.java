package com.example.returndesk.refund;
import static org.junit.jupiter.api.Assertions.*;
import com.example.returndesk.order.*; import com.example.returndesk.reason.ReturnReason; import com.example.returndesk.eval.*; import java.time.LocalDate; import java.util.*; import org.junit.jupiter.api.Test;
class RefundPolicyTest {
    LocalDate d = LocalDate.of(2026, 12, 1); RefundPolicy p = new RefundPolicy();
    Order o(int amt) { return new Order("ORD-1001", amt, OrderStatus.DELIVERED, d); }
    @Test void lastDay() { assertEquals(new RefundQuote(27_000, 3_000), p.quote(o(30_000), ReturnReason.CHANGE_OF_MIND, d.plusDays(7))); }
    @Test void expired() { assertEquals("PERIOD_EXPIRED", assertThrows(RefundNotAllowedException.class, () -> p.quote(o(30_000), ReturnReason.CHANGE_OF_MIND, d.plusDays(8))).code()); }
    @Test void small() { assertEquals(new RefundQuote(0, 2_000), p.quote(o(2_000), ReturnReason.CHANGE_OF_MIND, d)); }
    @Test void twice() { var repo = new InMemoryRefundRepository(); var s = new RefundService(repo, p); s.request(o(30_000), ReturnReason.DEFECTIVE, d); assertThrows(RefundNotAllowedException.class, () -> s.request(o(30_000), ReturnReason.DEFECTIVE, d)); assertEquals(1, repo.count()); }
    @Test void calib() { List<LabeledVerdict> v = new ArrayList<>(); for (int i = 0; i < 100; i++) { boolean h = i < 50; boolean j = h ? i < 46 : i >= 94; v.add(new LabeledVerdict("r" + i, h, j)); }
        var c = JudgeCalibration.of(v); assertEquals(.92, c.tpr(), 1e-9); assertEquals(.88, c.tnr(), 1e-9); assertEquals(.85, c.correctedPassRate(.80), 1e-9); }
}
