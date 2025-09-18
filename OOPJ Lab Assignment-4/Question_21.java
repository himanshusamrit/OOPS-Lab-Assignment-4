import java.util.*;
/*Data Processing Cleanup 
Scenario: A data processing system handles user form submissions and must always close database 
connections and clean up resources, whether the processing succeeds or fails. 
Task: Use finally block to ensure proper resource cleanup. 
Sample Input: 
(No input required) 
Expected Output: 
Exception occurred: Invalid input 
Data processing completed  */
public class Question_21 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        boolean dbConnectionOpen=false;

        try{
            dbConnectionOpen = true;
            System.out.println("Processing user form submissions...");

            throw new RuntimeException("Invalid input");
        } catch (RuntimeException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            
            if (dbConnectionOpen) {
                System.out.println("Closing database connection and cleaning up resources...");
                dbConnectionOpen = false; 
            }
            System.out.println("Data processing completed");
        }
    }

    
}
