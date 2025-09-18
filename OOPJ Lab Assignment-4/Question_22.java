import java.util.*;
/*Student Object Cleanup 
Scenario: A student management system creates student objects during registration. When these objects 
are no longer needed, the system should clean up resources before garbage collection. 
Task: Override finalize method to demonstrate cleanup during garbage collection. 
Sample Input: 
Student Name: Amit 
Expected Output: 
Student object for Amit is being garbage collected */
class Student {
    private String name;

    public Student(String name) {
        this.name = name;
        System.out.println("Student object for " + name + " is created");
    }
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Student object for " + name + " is being garbage collected");
        super.finalize();
    }
}
public class Question_22 {
    public static void main(String[] args) {
        Student s = new Student("Amit");
        s=null;
        System.gc();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("End of main method");
        
    }
    
}
