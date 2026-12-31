package com.example.returndesk.workflow;

import com.example.returndesk.order.Order;
import com.example.returndesk.reason.ReasonClassifier;
import com.example.returndesk.reason.ReturnReason;
import com.example.returndesk.refund.RefundPolicy;
import com.example.returndesk.refund.RefundQuote;
import com.example.returndesk.reply.ReplyDrafter;
import java.time.LocalDate;

public class ReturnWorkflow {
    private final ReasonClassifier classifier;
    private final RefundPolicy policy;
    private final ReplyDrafter drafter;

    public ReturnWorkflow(ReasonClassifier classifier, RefundPolicy policy,
                          ReplyDrafter drafter) {
        this.classifier = classifier;
        this.policy = policy;
        this.drafter = drafter;
    }

    public ReturnDraft prepare(Order order, String customerText, LocalDate requestedOn) {
        ReturnReason reason = classifier.classify(customerText);        // 모델
        RefundQuote quote = policy.quote(order, reason, requestedOn);   // 코드
        String reply = drafter.draft(reason, quote);                    // 모델
        return new ReturnDraft(reason, quote, reply);
    }
}
