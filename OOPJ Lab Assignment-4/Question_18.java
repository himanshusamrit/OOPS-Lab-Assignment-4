import java.util.*;
/*Ticket Number Verification 
Scenario: A ticketing system generates verification codes by reversing ticket numbers for security 
purposes. 
Task: Use StringBuffer to create verification codes. 
Sample Input: 
12345 
Expected Output: 
54321  */
public class Question_18 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        String n=sc.nextLine();

        StringBuffer sb=new StringBuffer(n);
        String verificationCode=sb.reverse().toString();

        System.out.println(verificationCode);
    }
    
}
