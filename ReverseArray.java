import java.util.Scanner;

public class ReverseArray{
    public static int reverseArrayNumber(int [] number){
    
    int store;
    for(int counter = 0; counter < number.length; counter++){
        for(int counterTwo; counterTwo < number.length - 1; counterTwo++){
        
//            int number[counterTwo] == number[counterTwo] + 1;
            
            store = number[counterTwo];    
            }
             
        }  
        return store;  
            
    }
public static void main(String... agrs){
    Scanner inputCollector = new Scanner(System.in);
    
    int [] number = new int [10];

   
    for(int count = 0; count < number.length; count++){
        System.out.print("Enter a number: ");
        number[count] = inputCollector.nextInt();
        
    
            System.out.print(reverseArrayNumber(number));
    
        }
    }

}







