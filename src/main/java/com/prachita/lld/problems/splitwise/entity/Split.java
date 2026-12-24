package main.java.com.prachita.lld.problems.splitwise.entity;

public class Split {
    Integer id;
    Integer userId;
    Double amount;
    public Split(Integer userId, Double amount) {
        this.userId = userId;
        this.amount = amount;
    }
}
