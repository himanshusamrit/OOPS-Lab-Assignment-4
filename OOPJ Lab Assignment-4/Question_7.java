import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;
/*Student List 
Scenario: A school management system tries to load a student list from a file at the beginning of each 
semester. Sometimes the file might not exist or be corrupted. 
Task: Simulate file reading operation and handle FileNotFoundException. 
Sample Input: 
student_list.txt 
Expected Output: 
File not found  */
public class Question_7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a filename: ");
        String filename=sc.nextLine();

        try{
            FileReader fr=new FileReader(filename);
            BufferedReader br=new BufferedReader(fr);

            String line;
            while((line = br.readLine())!=null){
                System.out.println(line);
            }
            br.close();
            fr.close();
        }catch(Exception e){
            System.out.println("File not found");
        }catch(Throwable e){
            System.out.println("Error reading file");
        }
        sc.close();

        
    }
    
}
