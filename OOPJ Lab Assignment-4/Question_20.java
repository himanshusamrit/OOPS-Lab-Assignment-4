import java.util.*;
/*Bank Account Security 
Scenario: A banking system needs to ensure that once a bank account ID is assigned, it cannot be 
changed for security and audit purposes. 
Task: Demonstrate the use of final variables in a banking context. 
Sample Input: 
Account ID: 101 
Expected Output: 
Account ID = 101 (cannot be changed) */
public class Question_20 {
    private final int accountId;

     public Question_20(int accountId) {
        this.accountId = accountId;
    }
    public int getAccountId() {
        return accountId;
    }

    public static void main(String[] args){
        Question_20 account = new Question_20(101);

        System.out.println("Account ID = " + account.getAccountId() + " (cannot be changed)");


    }
    
}
