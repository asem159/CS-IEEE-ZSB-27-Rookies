
import java.util.Arrays;
import java.util.Scanner;

public class B {
   
    
    public static void main(String args[])  {
        Scanner input = new Scanner(System.in);
       int t = input.nextInt();

        while (t-- > 0) {
            int n = input.nextInt();
            int a = -1, b = -1;

            // search lower number a    
            for (int i = 2; i * i <= n; i++) {// i*i<=n ------> i<=n^0.5
                if (n % i == 0) {
                    a = i;
                    n /= i;
                    break;
                }
            }

            // search median number b 
            if (a != -1) {
                for (int i = a + 1; i * i <= n; i++) {
                    if (n % i == 0) {
                        b = i;
                        n /= i;
                        break;
                    }
                }
            }

            // search  number c=n (reminder)
            if (a != -1 && b != -1 && n >= 2 && n != a && n != b) {
                System.out.println("YES");
                System.out.println(a + " " + b + " " + n);
            } else {
                System.out.println("NO");
            }
        }
    }
} 