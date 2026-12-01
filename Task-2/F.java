import java.util.Scanner;

public class F {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
/*
a b c
d e f 
g h i

هنقلل الاحتمالات ل 4 احتمالات 
للتسهيل 
والباقي يتحسب من eq
a b 
d e


*/
        int h1 = input.nextInt();
        int h2 = input.nextInt();
        int h3 = input.nextInt();
        int w1 = input.nextInt();
        int w2 = input.nextInt();
        int w3 = input.nextInt();
        int ways = 0;
        for (int a = 1; a <= 30; a++) {
          for (int b = 1; b <= 30; b++) {
                int c = h1 - a - b;
                if (c <= 0) continue; 

            for (int d = 1; d <= 30; d++) {
                    int g = w1 - a - d;
                    if (g <= 0) continue;
                for (int e = 1; e <= 30; e++) {
                   int f = h2 - d - e;
                   int h = w2 - b - e;
                      if (f <= 0 || h <= 0) continue;
                      int i = w3 - c - f;
                      if (i <= 0) continue;
                      if (g + h + i == h3) {
                      ways++;
                  }
                 }
              }
           }
        }

        System.out.println(ways);
       

    }
} 