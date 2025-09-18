import java.util.*;
/*Remove Outdated Information 
Scenario: An academic system maintains course information that includes year details. When information 
becomes outdated, the year needs to be removed. 
Task: Use StringBuffer to remove outdated information. 
Sample Input: 
Original text: CDAC Kharghar 2024 
Exact substring to delete: 2024 
Expected Output: 
CDAC Kharghar */
public class Question_17 {
    public static void main(String[] args) {
         String original = "CDAC Kharghar 2024";
        String toRemove = "2024";

        StringBuffer sb = new StringBuffer(original);

        int start = sb.indexOf(toRemove);

        if (start != -1) {

            sb.delete(start, start + toRemove.length());
        }

        System.out.println(sb.toString().trim());
        
    }
    
}
