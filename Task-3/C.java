import java.util.Arrays;
import java.util.Scanner;

public class C {
    
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
       int x = input.nextInt();
        double y = input.nextDouble();

        if (x % 5 == 0 && (x + 0.50) <= y) {
           y = y - x - 0.50;
        }
        System.out.printf("%.2f\n", y);

    }
} 