package com.example.returndesk.workflow;
import com.example.returndesk.order.Order; import com.example.returndesk.reason.*; import com.example.returndesk.refund.*; import com.example.returndesk.reply.ReplyDrafter; import java.time.LocalDate;
public class ReturnWorkflow {
    private final ReasonClassifier classifier; private final RefundPolicy policy; private final ReplyDrafter drafter;
    public ReturnWorkflow(ReasonClassifier c, RefundPolicy p, ReplyDrafter d) { classifier = c; policy = p; drafter = d; }
    public ReturnDraft prepare(Order order, String customerText, LocalDate requestedOn) {
        ReturnReason reason = classifier.classify(customerText);
        RefundQuote quote = policy.quote(order, reason, requestedOn);
        return new ReturnDraft(reason, quote, drafter.draft(reason, quote));
    }
}
