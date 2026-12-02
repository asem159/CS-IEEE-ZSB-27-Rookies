import java.util.Arrays;
import java.util.Scanner;

public class B {
   
    
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
       int n = input.nextInt();
        int k = input.nextInt();
        
        int size = 2 * n + 1;
        int[] r = new int[size];
        
        for (int i = 0; i < size; i++) {
           r[i] = input.nextInt();
        }
        
       
        for (int i = 1; i < size; i += 2) {
         if (k > 0 && r[i] - 1 > r[i - 1] && r[i] - 1 > r[i + 1]) {
                r[i]--;
                k--;
        }
        }
        
        for (int i = 0; i < size; i++) {
          System.out.print(r[i] + (i == size - 1 ? "" : " "));
        }
    }
} 