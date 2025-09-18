import java.util.*;
/* Employee Data 
Scenario: An HR system needs to calculate hourly wage by dividing an employee's salary by working 
hours. The system must handle both invalid employee indices and division by zero. 
 
Task: Create a method with nested try-catch blocks to handle multiple exception scenarios. 
 
Sample Input: 
2 
5000 6000 
0 
5 
 
Expected Output: 
Division by zero 
or 
Invalid index */
public class Question_4 {
public static void calculateWage(int[] salaries, int index, int hours){
    try{
        int salary=salaries[index];
    try{
        int wage=salary/hours;
        System.out.println("Hourly wage: "+wage);
       
    }catch(ArithmeticException e){
        System.out.println("Division by zero");
    }
    }catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Invalid index");

    }
}

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n=sc.nextInt();
        int[] salaries=new int[n];

        for(int i=0;i<n;i++){
            salaries[i]=sc.nextInt();
        }
        int index=sc.nextInt();
        int hours=sc.nextInt();
        calculateWage(salaries, index, hours);
    }
    
}
