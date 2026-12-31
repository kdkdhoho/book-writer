package com.example.returndesk.reply;

import com.example.returndesk.reason.ReturnReason;
import com.example.returndesk.refund.RefundQuote;

public interface ReplyDrafter {

    String draft(ReturnReason reason, RefundQuote quote);
}
