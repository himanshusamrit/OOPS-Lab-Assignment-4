import java.util.*;
/*: Salary Split 
Scenario: You are developing a payroll system for a company. The HR department wants to distribute a 
bonus equally among employees in a department. However, sometimes a department might have zero 
employees due to restructuring. 
 
Task: Create a method that divides a bonus amount among employees and handles the case when the 
number of employees is zero. 
 
Sample Input: 
10000 
0 
 
Expected Output: 
Error: Division by zero not allowed  */
public class Question_1 {
    public static void distributedBonus(double bonus, int employee){
        if(employee==0){
            System.out.println("Error: Divison by zero not allowed.");
        }
        else{
            double share=bonus/employee;
            System.out.println("Each employee get"+share);
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a bonus: "); 
        double bonus=sc.nextDouble();

        System.out.println("Enter a employee: ");
        int employee=sc.nextInt();

        distributedBonus(bonus, employee);
    }
    
}
