import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Scanner;
import java.io.IOException;
public class A {
   
    
    public static void main(String args[]) throws IOException {
        Scanner input = new Scanner(System.in);
        final int MAX_X = 1_000_000;
        int[] divCount = new int[MAX_X + 1];
        for (int i = 1; i <= MAX_X; i++) {
            for (int j = i; j <= MAX_X; j += i) { // (بنجهزهم )
                divCount[j]++;
            }
        }
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        //faster from System.out.println(  بتخزن الارقام ثم تطبع مره)
        StringBuilder out = new StringBuilder();
        for (int q = 0; q < n; q++) {
            int x = Integer.parseInt(br.readLine().trim());
            out.append(divCount[x]).append('\n');
        }

        System.out.print(out);
    }
} 