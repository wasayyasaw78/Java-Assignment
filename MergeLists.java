import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeLists {
    public static List<Integer> mergeSortedLists(List<Integer> list1, List<Integer> list2) {
        List<Integer> mergedList = new ArrayList<>(list1.size() + list2.size());
        int i = 0, j = 0;

        // Traverse both lists and append the smaller element
        while (i < list1.size() && j < list2.size()) {
            if (list1.get(i) <= list2.get(j)) {
                mergedList.add(list1.get(i));
                i++;
            } else {
                mergedList.add(list2.get(j));
                j++;
            }
        }

        // Append remaining elements from list1, if any
        while (i < list1.size()) {
            mergedList.add(list1.get(i));
            i++;
        }

        // Append remaining elements from list2, if any
        while (j < list2.size()) {
            mergedList.add(list2.get(j));
            j++;
        }

        return mergedList;
    }

    public static void main(String[] args) {
        List<Integer> list1 = ArrayList.class.cast(new ArrayList<>(Arrays.asList(1, 3, 5, 7)));
        List<Integer> list2 = ArrayList.class.cast(new ArrayList<>(Arrays.asList(2, 4, 6, 8)));

        List<Integer> output = mergeSortedLists(list1, list2);
        System.out.println("Output: " + output);
    }
}
