
        import java.util.Arrays;
import java.util.Scanner;

public class D {
    
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
    int a = input.nextInt();
    int b = input.nextInt();

        if (a < b) {
          for (int i = 0; i < b; i++) {
             System.out.print(a);
            }
        } else {
           for (int i = 0; i < a; i++) {
                System.out.print(b);
            }
        }
        System.out.println();

    }
} 