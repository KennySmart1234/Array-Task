
import java.util.Arrays;
import java.util.Scanner;

public class  TaskOne{
    public static int[] storedArray(int [] integers){

                return integers;                   
                } 
                           
                
                                    
public static void main(String... agrs){

Scanner inputCollector = new Scanner(System.in);

   
    int [] integers = new int [10];
    
        for(int count = 0; count < integers.length; count++){
             System.out.print("Enter a number: ");
             integers[count] = inputCollector.nextInt();
                }       
       
       
    System.out.print(Arrays.toString(storedArray(integers)));      
       
        }



    }
























