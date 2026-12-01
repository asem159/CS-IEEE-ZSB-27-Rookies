import java.util.Arrays;
import java.util.Scanner;

public class G {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        int q=input.nextInt();
        while (q-->0) {
             int n = input.nextInt();
            boolean isTrue=true;
            String s=input.next();
            String t=input.next();
            char[] s_arr = s.toCharArray();
            char[] t_arr= t.toCharArray();
            Arrays.sort(s_arr);
            Arrays.sort(t_arr);
            for(int i=0;i<n;i++){
               if( s_arr[i]!=t_arr[i]){
                   isTrue=false;
                break;
               }
            }
                if(isTrue)
                    System.out.println("YES");
                else
                    System.out.println("NO");
            
        }

    }
} 