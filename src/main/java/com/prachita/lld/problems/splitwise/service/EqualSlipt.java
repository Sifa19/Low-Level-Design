package main.java.com.prachita.lld.problems.splitwise.service;

import java.util.ArrayList;
import java.util.List;

import main.java.com.prachita.lld.problems.splitwise.entity.Split;

public class EqualSlipt implements SplitStrategy {

    public List<Split> calculateSplit(double totalAmount, List<Integer> userIds, List<Double> values){
        int groupSize = userIds.size();
        Double balance = totalAmount/groupSize;

        List<Split> splits = new ArrayList<>();

        for(int userId:userIds){
            splits.add(new Split(userId,balance));
        }

        return splits;
    }
    
}
