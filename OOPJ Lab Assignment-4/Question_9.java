import java.util.*;
/*Marks Validation 
Scenario: An online examination system needs to validate that marks entered by teachers are within valid 
range (0-100). Negative marks should not be allowed. 
Task: Create a marks validation method that throws an exception for invalid marks. 
Sample Input: -5 
Expected Output: 
Invalid marks  */
public class Question_9 {
    public static void validateMarks(int marks) throws Exception{
        if(marks<0 || marks>100){
            throw new Exception("Invalid marks");
        }else{
            System.out.println("Marks accepted: "+marks);
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a marks: ");
        int marks=sc.nextInt();

        try{
            validateMarks(marks);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }
    
}
