import java.util.*;

class RevBin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int rev = 0;

        while (n > 0) {
            rev = rev * 2 + (n % 2);
            n /= 2;
        }

        System.out.println(rev);
    }
}