
package main.java.com.prachita.lld.problems.splitwise;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import main.java.com.prachita.lld.problems.splitwise.entity.Group;
import main.java.com.prachita.lld.problems.splitwise.entity.User;
import main.java.com.prachita.lld.problems.splitwise.enums.SplitType;

/**
 * SplitwiseSimulation
 */
public class SplitwiseSimulation {

    void main() {
        
        List<Integer> userIds = new ArrayList<>();

        User rahul = new User(1,"Rahul");
        userIds.add(1);
        User sameer = new User(2,"Sameer");
        userIds.add(2);
        User kunal = new User(3,"Kunal");
        userIds.add(3);
        User yash = new User(4,"Yash");
        userIds.add(4);


        Group boys = new Group(1,"Boys");
        boys.setUsers(userIds);

        boys.addExpense(1,800.00,new ArrayList<>(List.of(0.00,100.00,50.00,200.00)),SplitType.PERCENTAGE);
        boys.addExpense(1,800.00,new ArrayList<>(),SplitType.EXACT);
        boys.addExpense(1,800.00,new ArrayList<>(List.of(0.00,100.00,50.00,200.00)),SplitType.EQUAL);
        

    }
    
}