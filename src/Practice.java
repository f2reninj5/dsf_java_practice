import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;

public class Practice {

    // 1. Return the sum of numbers from 1 to n (inclusive)
    // triangular(3) = 1 + 2 + 3 = 6

    /**
     * a) using a for loop
     */
    public static int triangularFor(int n) {
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        return sum;
    }

    /**
     * b) using a while loop
     */
    public static int triangularWhile(int n) {
        int sum = 0;
        int i = 1;

        while (i <= n) {
            sum += i;
            i++;
        }

        return sum;
    }

    /**
     * c) without using any loops (optional)
     */
    public static int triangular(int n) {
        return n * (n + 1) / 2;
    }

    // 2. Return the number of times target appears in list
    // "a" appears in ["a", "b", "a"] 2 times

    public static int countOccurrences(ArrayList<String> list, String target) {
        int count = 0;

        for (String s : list) {
            if (s.equals(target)) {
                count++;
            }
        }

        return count;
    }

    // 3. Return the average of numbers (as double)
    // average of [2, 3, 5] is 3.33

    public static double average(int[] arr) {
        double sum = 0;

        for (int i : arr) {
            sum += i;
        }

        return sum / arr.length;
    }

    // 4. Return true if name exists in the map
    // "Sam" is a value in {0: "Alex", 4: "Sam"}

    public static boolean containsName(HashMap<Integer, String> map, String name) {
        return map.containsValue(name);
    }

    // 5. Safely convert String to Integer (return null if invalid)
    // "12" becomes 12
    // "abc" becomes null

    public static Integer safeParse(String s) {
        try {
            return Integer.valueOf(s);
        } catch (NumberFormatException e) {
            return null;
        }

    }

    // 6. Return a list with duplicate entries removed
    // ["a", "b", "a"] with duplicates removed is ["a", "b"]

    public static ArrayList<Integer> removeDuplicates(ArrayList<Integer> list) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>(list);
        return new ArrayList<>(set);
    }

    // 7. Return all even numbers from 1 to n (inclusive)
    // evensUpTo(6) is [2, 4, 6]

    public static ArrayList<Integer> evensUpTo(int n) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 2; i <= n; i += 2) {
            list.add(i);
        }

        return list;
    }
}
