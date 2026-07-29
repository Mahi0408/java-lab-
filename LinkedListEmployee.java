import java.util.*;

public class LinkedListEmployee {
    public static void main(String[] args) {

        LinkedList<Integer> employeeIds = new LinkedList<>();

        employeeIds.add(101);
        employeeIds.add(102);
        employeeIds.add(103);
        employeeIds.add(104);
        employeeIds.add(105);

        System.out.println("Forward Order:");
        for (int id : employeeIds) {
            System.out.print(id + " ");
        }

        System.out.println();

        System.out.println("Reverse Order:");
        ListIterator<Integer> iterator = employeeIds.listIterator(employeeIds.size());

        while (iterator.hasPrevious()) {
            System.out.print(iterator.previous() + " ");
        }
    }
}