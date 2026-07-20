import java.util.Scanner;

public class SortNames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String names[] = new String[5];

        System.out.println("Enter 5 Names:");
        for (int i = 0; i < 5; i++) {
            names[i] = sc.nextLine();
        }

        System.out.print("Order (A/D): ");
        char order = sc.next().charAt(0);

        // Bubble Sort
        for (int i = 0; i < names.length - 1; i++) {
            for (int j = i + 1; j < names.length; j++) {
                if (names[i].compareTo(names[j]) > 0) {
                    String temp = names[i];
                    names[i] = names[j];
                    names[j] = temp;
                }
            }
        }

        System.out.println("Sorted Names:");

        if (order == 'A' || order == 'a') {
            for (String name : names)
                System.out.println(name);
        } else {
            for (int i = names.length - 1; i >= 0; i--)
                System.out.println(names[i]);
        }
    }
}