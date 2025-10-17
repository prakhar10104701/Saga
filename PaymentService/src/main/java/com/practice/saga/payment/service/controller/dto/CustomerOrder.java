package com.practice.saga.payment.service.controller.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CustomerOrder {
    private String item;
    private int quantity;
    private double amount;
    private String paymentMethod;
    private long orderId;
    private String address;

}
