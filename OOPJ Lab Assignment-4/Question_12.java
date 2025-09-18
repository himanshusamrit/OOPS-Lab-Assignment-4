import java.util.*;
/* Remove Extra Text 
Scenario: An automated message system sometimes adds extra text that needs to be removed before 
sending messages to students. 
Task: Use StringBuilder to clean up message content. 
Sample Input: 
Original Text: Please read - Do not disturb 
Exact substring to delete: - Do not disturb 
Expected Output: 
Please read */
public class Question_12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String original="Please read - Do not disturb";
        String toRemove=" - Do not disturb";

        StringBuilder sb=new StringBuilder(original);
        int start=sb.indexOf(toRemove);
        if(start!=-1){
            sb.delete(start,start+toRemove.length());
        }
        System.out.println("Cleaned Text: "+sb.toString().trim());

        
    }
    
}
