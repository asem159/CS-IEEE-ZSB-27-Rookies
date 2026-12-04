
import java.util.Arrays;
import java.util.Scanner;

public class E {
   
    
    public static void main(String args[])  {
        Scanner input = new Scanner(System.in);
    
      int t = input.nextInt();
        // 2x + 4y = n
        //x=n/2 - 2y 
        while (t-- > 0) {
            int n = input.nextInt();
          if (n % 2 != 0) {
                System.out.println(0);
        }  else {
              System.out.println((n / 4) + 1);
            }
     }
    }
} 