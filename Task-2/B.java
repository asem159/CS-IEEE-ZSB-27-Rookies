import java.util.Scanner;

public class B {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        String str = input.next();
        boolean isTrue = false; 

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) >= 'a' && str.charAt(i) <= 'z') {
                isTrue = true;
                break;
            }
        } 

        if (!isTrue) {
            for (int i = 0; i < str.length(); i++) {
                char c = str.charAt(i);
              if (c >= 'a' && c <= 'z') {
                    System.out.print((char) (c - 32));
              } else {
                    System.out.print((char) (c + 32));
            }
            }
        } else {
            System.out.println(str);
        }
    }
} 