import java.util.*;
/*Notification Update 
Scenario: A university notification system needs to update announcements when exam schedules change. 
The system should efficiently replace old information with new information. 
Task: Use StringBuilder to update notification messages. 
Sample Input: 
Original text: Exam postponed 
Text to find: postponed 
Replacement Text: rescheduled 
Expected Output: 
Exam rescheduled  */
public class Question_11 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String OriginalText=sc.nextLine();
        String TextToFind=sc.nextLine();
        String ReplacementText=sc.nextLine();

        StringBuilder sb=new StringBuilder(OriginalText);
        int start=sb.indexOf(TextToFind);

        if(start!=-1){
            int end = start + TextToFind.length();
            sb.replace(start,end,ReplacementText);
        }
        System.out.println(sb.toString());


    }
    
}
