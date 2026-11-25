
        

import java.util.Scanner;
 public class G {
     public static void main(String args[]){
         Scanner input =new Scanner(System.in);
         
        int H = input.nextInt();
        int W = input.nextInt();
        
        int r1 = -1, c1 = -1,r2 = -1, c2 = -1;

       for (int i = 0; i < H; i++) {
            String row = input.next();
            for (int j = 0; j < W; j++) {
             if (row.charAt(j) == 'o') {
              if (r1 == -1) {
                 r1 = i;
                 c1 = j;
                    }
             else {
                 r2 = i;
                   c2 = j;
                 }
             }
            }
        }
        
        int M = Math.abs(r1 - r2) + Math.abs(c1 - c2);
        System.out.println(M);
       
        
        
        } 
        }



