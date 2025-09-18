import java.util.*;
/*Room Allocation Update 
Scenario: A facility management system assigns rooms to different activities and needs to insert building 
information into existing room numbers. 
Task: Use StringBuffer to update room allocation information. 
Sample Input: 
Original text: 101 
Text to insert: New Building  
Insert index: 0 
Expected Output: 
New Building 101 */
public class Question_16 {
    public static void main(String[] args){
        String original = "101";
        String buildingInfo = "New Building ";
        int insertIndex = 0;

        StringBuffer sb = new StringBuffer(original);

        sb.insert(insertIndex, buildingInfo);

        System.out.println( sb.toString());

    }
    
}
