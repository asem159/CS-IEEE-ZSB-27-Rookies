import java.util.Arrays;
import java.util.Scanner;

public class A {
    public static int find_num_att(int H ,int A){
          if(A>H)
            return 1;
        else{
            if(H%A==0)
                return H/A;
            else return(int)(H/A)+1;
        }

    }
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        int h =input.nextInt();
        int a =input.nextInt();
        System.out.println(find_num_att(h,a));

    }
} 