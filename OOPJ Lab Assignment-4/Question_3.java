import java.util.*;
/*  Age Input
Scenario: A registration form for an online course asks for the user's age. Sometimes users accidentally 
enter text instead of numbers, causing the system to crash. 
 
Task: Create a registration system that safely converts age input from string to integer. 
 
Sample Input: 
eighteen 
 
Expected Output: 
Invalid number format */
public class Question_3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a age: ");
        String str=sc.nextLine();

        try{
            int age=Integer.parseInt(str);
            System.out.println("Registration successful. Age: "+age);
        }catch(Exception e){
            System.out.println("Invalid number format");
        }

        
    }
    
}
