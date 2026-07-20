import java.util.*;

class SimpleInt {

    static double interest(double p, int y, char c) {
        double r = (c == 'y' || c == 'Y') ? 12 : 10;
        return (p * y * r) / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double p = sc.nextDouble();
        int y = sc.nextInt();
        char c = sc.next().charAt(0);

        System.out.println(interest(p, y, c));
    }
}