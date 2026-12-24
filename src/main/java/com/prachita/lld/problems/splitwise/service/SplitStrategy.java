package main.java.com.prachita.lld.problems.splitwise.service;

import java.util.List;

import main.java.com.prachita.lld.problems.splitwise.entity.Split;

/**
 * SliptStrategy
 */
public interface SplitStrategy {

    List<Split> calculateSplit(double totalAmount,List<Integer> userIds, List<Double> values);
    
}