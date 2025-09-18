import java.util.*;
/*Report Title 
Scenario: A report generation system needs to modify document titles by adding department names and 
updating formatting. 
Task: Use StringBuilder method chaining to efficiently modify report titles. 
Sample Input: 
Original title: Annual Report 
Department Name: CDAC 
Expected Output: 
Annual CDAC Report */
public class Questiom_14 {
    public static void main(String[]args){
        String originalTitle = "Annual Report";
        String department = "CDAC";

        StringBuilder sb = new StringBuilder(originalTitle);

        
        String modifiedTitle = sb.insert(sb.indexOf("Report"), department + " ")
                                 .toString();

        System.out.println("Modified Title: " + modifiedTitle);


    }
    
}
