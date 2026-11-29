package com.prachita.lld.problems.parkinglot.domain;

import java.util.UUID;

import com.prachita.lld.problems.parkinglot.enums.RuleType;
import com.prachita.lld.problems.parkinglot.enums.SlotType;

/**
 * PricingRule
 */
public class PricingRule {

    private UUID id;
    private SlotType vehicleType;
    private double ratePerHour;
    private double flatRate;
    private RuleType ruleType;
}