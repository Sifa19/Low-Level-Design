package main.java.com.prachita.lld.problems.splitwise.service;

import main.java.com.prachita.lld.problems.splitwise.enums.SplitType;

public class SplitFactory {
    
    public static SplitStrategy getSplitStrategy(SplitType splitType){
        
        switch (splitType) {
            case SplitType.EXACT: return new ExactSlipt();
            case SplitType.EQUAL: return new EqualSlipt();
            case SplitType.PERCENTAGE: return new PercentageSplit();
            default: return null;
        }
    }
}
