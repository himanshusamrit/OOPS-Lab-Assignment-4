import java.util.*;
/*Message Update System 
Scenario: A communication system needs to update message status from "Old Notice" to "Updated 
Notice" when information is refreshed. 
Task: Use StringBuffer to update message status. 
Sample Input: 
Original text: Old Notice 
Text to find: Old 
Replacement text: Updated 
Expected Output: 
Updated Notice */
public class Question_19 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StringBuffer message = new StringBuffer("Old Notice");

        String textToFind = "Old";
        String replacementText = "Updated";
        
        int startIndex = message.indexOf(textToFind);

        if (startIndex != -1) {
            message.replace(startIndex, startIndex + textToFind.length(), replacementText);
        }

        System.out.println(message.toString());

    }
    
}
