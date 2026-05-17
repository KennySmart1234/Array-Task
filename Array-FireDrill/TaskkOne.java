

import java.util.Scanner;

public class TaskOne{

    public static int[] collectTenInput(Scanner inputCollector){
    int[] number = new int [10];
    for(int count = 0; count < 10; count++){
    System.out.print("Enter a number: ");
    
    number[count] = inputCollector.nextInt();
    
    
        }
        
        return number;
    
    
    }

}


