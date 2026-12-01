import java.util.Arrays;
import java.util.Scanner;
 public class A
 
       {
     public static void main(String args[]){
         Scanner input =new Scanner(System.in); 

         int t = input.nextInt();
            while (t-- > 0) {
               int n =input.nextInt();
               String str=input.next();
               char [] ch=new char[n];

               for(int i=0;i<n;i++){
                ch[i]=str.charAt(i);

               }
               int No_ballon=2;// start i=1
               Arrays.sort(ch);
               for(int i=1; i<n;i++){
              if(ch[i]!=ch[i-1])
                No_ballon+=2;
            else No_ballon++;
               }
               System.out.println(No_ballon);
 }
}
 }