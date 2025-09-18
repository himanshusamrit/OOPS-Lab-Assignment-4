import java.util.*;
/* Greeting Message 
Scenario: A learning management system generates personalized greeting messages for students. The 
system starts with a basic greeting and adds course-specific information. 
Task: Use StringBuilder to create a personalized greeting message. 
Sample Input: 
Initial Text: Hello 
Text to insert: CDAC  
Insert Index: 6 
Text to append: Java Student 
Expected Output: 
Hello CDAC Java Student */
public class Question_10 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String initialText=sc.nextLine();
        String TextToInsert=sc.nextLine();
        int insertIndex=sc.nextInt();
        sc.nextLine();
        String TextToAppend=sc.nextLine();

        StringBuilder sb=new StringBuilder(initialText);
        sb.insert(insertIndex," "+TextToInsert);
        sb.append(" "+TextToAppend);
        System.out.println(sb.toString());


    }
    
}
