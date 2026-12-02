import java.util.Arrays;
import java.util.Scanner;

public class D {
    
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
      int n = input.nextInt();
      int k = input.nextInt();  
      int digits = 0;
        while (n > 0) {
            n /= k;
            digits++;
        }
        System.out.println(digits);

    }
} 