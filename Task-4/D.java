import java.util.Scanner;

public class D {
    // دالة إقليدس لحساب العامل المشترك الأكبر GCD
    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long x = sc.nextLong();
        //AI (مش فاهم من الاخر )
        long ansA = 1, ansB = x;

        for (long i = 1; i * i <= x; i++) {
            if (x % i == 0) {
                long j = x / i;
                if (gcd(i, j) == 1) {
                    ansA = i;
                    ansB = j;
                }
            }
        }

        System.out.println(ansA + " " + ansB);
    }
}