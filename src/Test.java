import java.util.ArrayList;

public class Test {
    private static void test(String name, boolean passed) {
        if (passed) {
            System.out.println("✅ " + name);
        } else {
            System.out.println("❌ " + name);
        }
    }

    private static void testTriangular() {
        test(
                "triangularFor",
                Practice.triangularFor(1) == 1 &&
                        Practice.triangularFor(5) == 15 &&
                        Practice.triangularFor(241) == 29161
        );

        test(
                "triangularWhile",
                Practice.triangularWhile(1) == 1 &&
                        Practice.triangularWhile(5) == 15 &&
                        Practice.triangularWhile(241) == 29161
        );

        test(
                "triangular",
                Practice.triangular(1) == 1 &&
                        Practice.triangular(5) == 15 &&
                        Practice.triangular(241) == 29161
        );
    }

    private static void testCountOccurrences() {
        ArrayList<String> words = new ArrayList<>();
        words.add("a");
        words.add("b");
        words.add("a");
        words.add("c");
        words.add("b");
        words.add("a");
        words.add("c");
        words.add("b");
        words.add("a");
        words.add("a");
        words.add("a");

        test(
                "countOccurrences",
                Practice.countOccurrences(words, "a") == 6 &&
                        Practice.countOccurrences(words, "b") == 3 &&
                        Practice.countOccurrences(words, "c") == 2
        );
    }

    private static void testAverage() {
        test(
                "average",
                Practice.average(new int[]{2, 4, 6}) == 12.0 / 3 &&
                        Practice.average(new int[]{-1, -10, 3, 5, -3}) == -6.0 / 5 &&
                        Practice.average(new int[]{2, 3, 5}) == 10.0 / 3
        );
    }

    public static void main(String[] args) {
        testTriangular();
        testCountOccurrences();
        testAverage();

//        ArrayList<Integer> nums = new ArrayList<>();
//        nums.add(1);
//        nums.add(2);
//        nums.add(1);
//        nums.add(3);
//
//        ArrayList<Integer> unique =
//                Practice.removeDuplicates(nums);
//
//        test("removeDuplicates",
//                unique.size() == 3 && unique.contains(2));
//
//        HashMap<Integer, String> map = new HashMap<>();
//        map.put(1, "Alex");
//        map.put(2, "Sam");
//
//        test("containsName",
//                Practice.containsName(map, "Sam"));
//
//        test("safeParse valid",
//                Practice.safeParse("123") == 123);
//
//        test("safeParse invalid",
//                Practice.safeParse("abc") == null);
//
//        ArrayList<Integer> evens =
//                Practice.evensUpTo(6);
//
//        test("evensUpTo",
//                evens.equals(
//                        Arrays.asList(2, 4, 6)
//                ));
//
//        System.out.println("\nDone.");
    }
}
