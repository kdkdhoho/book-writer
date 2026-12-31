package com.example.returndesk.order;

import java.time.LocalDate;

public record Order(String orderId, int paidAmount, OrderStatus status, LocalDate deliveredOn) {
}
