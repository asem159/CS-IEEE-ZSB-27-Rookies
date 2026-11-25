

import java.util.Scanner;
 public class E {
     public static void main(String args[]){
         Scanner input =new Scanner(System.in);
         
         int t = input.nextInt();
        String word="codeforces";
        while (t-- > 0) {
             char ch=input.next().charAt(0);
             boolean found=false;
             for(char c: word.toCharArray()){
                  if(c==ch) {
                    found="true";
                    break;
                  }
             }
             if (found) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        
        
        } 
        }



