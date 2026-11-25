import java.util.Scanner;
 public class B {
     public static void main(String args[]){
         Scanner input =new Scanner(System.in);
         int n =input.nextInt();
         int ans_c=0;
         for(int i=0;i<n;i++){
           int a1=input.nextInt();
           int a2=input.nextInt();
          int  a3=input.nextInt();
            if(a1+a2+a3>=2) ans_c++;

         }
         System.out.println(ans_c);
        
        
        } 
        }