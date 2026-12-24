package main.java.com.prachita.lld.problems.splitwise.entity;

import java.util.List;
import java.util.Map;
import java.util.UUID;


public class User {
    
    private Integer id;
    private String name;
    private List<Integer> groupIds;
    private Map<Integer,Double> expenses;
    public User(Integer id , String name) {
        this.id = id;
        this.name = name;
    }
    public Integer getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public List<Integer> getGroupIds() {
        return groupIds;
    }
    public Map<Integer, Double> getExpenses() {
        return expenses;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setGroupIds(List<Integer> groupIds) {
        this.groupIds = groupIds;
    }
    public void setExpenses(Map<Integer, Double> expenses) {
        this.expenses = expenses;
    }


}
