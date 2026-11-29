
package com.prachita.lld.problems.parkinglot.domain;

import java.time.LocalTime;
import java.util.UUID;

import com.prachita.lld.problems.parkinglot.enums.PaymentStatus;

/**
 * Receipt
 */
public class Receipt {

    private UUID id;
    private UUID ticketId;
    private LocalTime exitTime;
    private double totalFee;
    private PaymentStatus paymentStatus;
}