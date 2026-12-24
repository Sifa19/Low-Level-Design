package main.java.com.prachita.lld.problems.splitwise.entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import main.java.com.prachita.lld.problems.splitwise.enums.SplitType;
import main.java.com.prachita.lld.problems.splitwise.service.SplitFactory;
import main.java.com.prachita.lld.problems.splitwise.service.SplitStrategy;

public class Group {
    
    private Integer id;
    private String name;
    private Double amount;
    private Integer userId;
    private List<Integer> users = new ArrayList<>();
    private Map<Integer, Map<Integer, Double>> expenses = new HashMap<>();

   
    public Integer getUserId() {
        return userId;
    }
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
    public Double getAmount() {
        return amount;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }
    
    public Group(Integer id, String name) {
        this.id = id;
        this.name = name;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public List<Integer> getUsers() {
        return users;
    }
    public void setUsers(List<Integer> users) {
        this.users = users;
    }
    public Map<Integer, Map<Integer, Double>> getExpenses() {
        return expenses;
    }
    public void setExpenses(Map<Integer, Map<Integer, Double>> expenses) {
        this.expenses = expenses;
    }
    public void addExpense(Integer userId, Double amount,SplitType splitType) {

        this.userId = userId;
        this.amount = amount;

        SplitStrategy strategy = SplitFactory.getSplitStrategy(splitType);
        List<Split> splits = strategy.calculateSplit(amount,users,null);

        updateExpenses(userId,splits);
        
    }

    public void addExpense(Integer userId, Double amount,List<Double> amounts,SplitType splitType) {

        this.userId = userId;
        this.amount = amount;

        SplitStrategy strategy = SplitFactory.getSplitStrategy(splitType);
        List<Split> splits = strategy.calculateSplit(amount,users,amounts);

        updateExpenses(userId,splits);
        
    }

    private void updateExpenses(Integer paidByUserId,List<Split> splits){
        for(Split split : splits ){
            if(split.userId.equals(paidByUserId)) continue;
            int currUserId = split.userId;
            Double balance = split.amount;

            // currUserId owes userId -> subtract balance
            expenses.computeIfAbsent(currUserId, k -> new HashMap<>())
                    .merge(userId, -balance, Double::sum);

            // userId is owed by currUserId -> add balance
            expenses.computeIfAbsent(userId,k -> new HashMap<>())
                    .merge(currUserId, balance, Double::sum);
        }
    }
}
