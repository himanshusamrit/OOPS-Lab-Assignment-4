import java.util.*;
/*Exam Scores 
Scenario: A teacher is using a digital gradebook system to access student scores. Sometimes they might 
accidentally try to access the score of a student number that doesn't exist in the class roster. 
 
Task: Create a program that stores exam scores in an array and safely accesses student scores by index. 
 
Sample Input: 
3 
78 90 85 
5 
 
Expected Output: 
Invalid index accessed */
public class Question_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n=sc.nextInt();
        int scores[]=new int[n];
        for(int i=0;i<n;i++){
            scores[i]=sc.nextInt();
        }
        int index=sc.nextInt();

        try{
            System.out.println("Scores: "+scores[index]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid index accessed");

        }
        
    }
    
}
