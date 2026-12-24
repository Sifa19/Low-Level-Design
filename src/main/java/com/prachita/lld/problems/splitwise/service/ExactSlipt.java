package main.java.com.prachita.lld.problems.splitwise.service;

import java.util.ArrayList;
import java.util.List;

import main.java.com.prachita.lld.problems.splitwise.entity.Split;

public class ExactSlipt implements SplitStrategy {

    public List<Split> calculateSplit(double totalAmount, List<Integer> userIds, List<Double> values){
        
        int groupSize = userIds.size();
        List<Split> splits = new ArrayList<>();

        for(int i = 0;i<groupSize; i++){
            splits.add(new Split(userIds.get(i),values.get(i)));
        }

        return splits;
    }
    
}
