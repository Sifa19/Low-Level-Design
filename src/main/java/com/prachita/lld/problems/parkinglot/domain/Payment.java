package com.prachita.lld.problems.parkinglot.domain;

import java.util.UUID;

import com.prachita.lld.problems.parkinglot.enums.PaymentGateway;
import com.prachita.lld.problems.parkinglot.enums.PaymentStatus;

/**
 * Payment
 */
public class Payment {

    private UUID id;
    private UUID ticketId;
    private double amount;
    private PaymentGateway gateway;
    private PaymentStatus status; 
}