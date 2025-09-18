import java.util.*;
/*Order Number Display 
Scenario: An e-commerce system generates invoice numbers and needs to display them in reverse order 
for verification purposes. 
Task: Use StringBuilder to reverse order numbers. 
Sample Input: 
INV2025 
Expected Output: 
5202VNI */
public class Question_13 {
    public static void main(String[] args) {
        String orderNumber="INV2025";
        StringBuilder sb=new StringBuilder(orderNumber);
        sb.reverse();
        System.out.println(sb.toString());
        
    }
    
}
