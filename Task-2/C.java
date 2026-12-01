import java.util.Scanner;

public class C {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        while (n-- > 0) {
            String s = input.next();
            int len = s.length();

            if (len > 10) {
                System.out.println("" + s.charAt(0) + (len - 2) + s.charAt(len - 1));
            } else {
                System.out.println(s);
            }
        }
    }
} 