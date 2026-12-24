package main.java.com.prachita.lld.problems.splitwise.entity;

import java.util.List;

public class Expense {
    Integer id;
    String description;
    Integer userId;
    Integer groupId;
    Double amount;
    List<Split> splits;
}
