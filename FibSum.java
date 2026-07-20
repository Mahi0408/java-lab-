import java.util.*;

class FibSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int last = 2 * n;
        int a = 0, b = 1;
        int sum = 0;

        for (int i = 0; i <= last; i++) {
            if (i % 2 == 0)
                sum += a;

            int c = a + b;
            a = b;
            b = c;
        }

        System.out.println(sum);
    }
}