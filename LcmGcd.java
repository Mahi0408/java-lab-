import java.util.*;

class LcmGcd {

    static int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int gcdAns = sc.nextInt();
        int lcmAns = gcdAns;

        for (int i = 1; i < n; i++) {
            int x = sc.nextInt();
            gcdAns = gcd(gcdAns, x);
            lcmAns = lcm(lcmAns, x);
        }

        System.out.println("GCD = " + gcdAns);
        System.out.println("LCM = " + lcmAns);
    }
}