import java.util.ArrayList;
import java.util.HashMap;

public class Test {
    private static void test(String name, boolean passed) {
        if (passed) {
            System.out.println("✅ " + name);
        } else {
            System.out.println("❌ " + name);
        }
    }

    private static void testTriangular() {
        test("triangularFor1", Practice.triangularFor(1) == 1);
        test("triangularFor2", Practice.triangularFor(5) == 15);
        test("triangularFor3", Practice.triangularFor(241) == 29161);

        test("triangularWhile1", Practice.triangularWhile(1) == 1);
        test("triangularWhile2", Practice.triangularWhile(5) == 15);
        test("triangularWhile3", Practice.triangularWhile(241) == 29161);

        test("triangular1", Practice.triangular(1) == 1);
        test("triangular2", Practice.triangular(5) == 15);
        test("triangular3", Practice.triangular(241) == 29161);

        System.out.println();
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

        test("countOccurrences1", Practice.countOccurrences(words, "a") == 6);
        test("countOccurrences2", Practice.countOccurrences(words, "b") == 3);
        test("countOccurrences3", Practice.countOccurrences(words, "c") == 2);

        System.out.println();
    }

    private static void testAverage() {
        test("average1", Practice.average(new int[]{2, 4, 6}) == 12.0 / 3);
        test("average2", Practice.average(new int[]{-1, -10, 3, 5, -3}) == -6.0 / 5);
        test("average3", Practice.average(new int[]{2, 3, 5}) == 10.0 / 3);

        System.out.println();
    }

    private static void testContainsName() {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(0, "Alex");
        map.put(4, "Sam");

        test("containsName1", Practice.containsName(map, "Sam"));
        test("containsName2", Practice.containsName(map, "Alex"));
        test("containsName3", !Practice.containsName(map, "Bob"));

        System.out.println();
    }

    public static void main(String[] args) {
        testTriangular();
        testCountOccurrences();
        testAverage();
        testContainsName();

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
