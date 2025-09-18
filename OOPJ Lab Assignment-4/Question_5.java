import java.util.*;
/*An e-commerce platform processes orders by calculating the total price (quantity × unit price). 
The system needs to handle invalid quantities and accessing non-existent products. 
 
Task: Create an order processing method that handles multiple exception types. 
 
Sample Input: 
0 
3 
299.99 499.99 199.99 
5 
 
Expected Output: 
Arithmetic Exception caught 
or 
Array Index Exception 
 */

public class Question_5 {
    public static void OrderProcessing(int quality, int productIndex, double[] prices){
        try{
            if(quality==0){
                throw new ArithmeticException();
            }
            double unitPrice=prices[productIndex];
            double total=quality * unitPrice;
        }catch(ArithmeticException e){
            System.out.println("Arithmetic Exception caught");
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Exception");

        }
    }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            int quality=sc.nextInt();
            int n=sc.nextInt();
            double[] prices=new double[n];
            for(int i=0;i<n;i++){
                prices[i]=sc.nextInt();
            }
        int productIndex=sc.nextInt();
        OrderProcessing(quality, productIndex, prices);

    
}
    
}
