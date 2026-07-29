import java.util.*;

public class ArrayListDuplicate {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(
                1, 2, 3, 2, 4, 5, 1, 6, 7, 6, 8, 9, 8, 10, 5));

        System.out.println("Original List:");
        System.out.println(list);

        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i).equals(list.get(j))) {
                    list.remove(j);
                    j--;
                }
            }
        }

        System.out.println("After Removing Duplicates:");
        System.out.println(list);
    }
}