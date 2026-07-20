import java.util.*;

class Vote {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();

        if (age >= 18)
            System.out.println("Eligible for Vote");
        else
            System.out.println("Allowed to vote after " + (18 - age) + " years");
    }
}