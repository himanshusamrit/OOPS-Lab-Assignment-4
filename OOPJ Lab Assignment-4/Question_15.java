import java.util.*;
/*Meeting Notification 
Scenario: A corporate meeting scheduler needs to build complete meeting notifications by adding time 
and location details to basic meeting announcements. 
Task: Use StringBuffer to create detailed meeting notifications. 
Sample Input: 
Base text: Meeting: 
Text to append: Friday at 5 PM 
Expected Output: 
Meeting: Friday at 5 PM */
public class Question_15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String baseText="Meeting: ";
        String details="Friday at 5 PM";

        StringBuffer sb=new StringBuffer(baseText);
        sb.append(details);
        System.out.println(sb.toString());

    }
    
}
