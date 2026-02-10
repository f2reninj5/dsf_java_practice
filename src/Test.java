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

    private static void testSafeParse() {
        Integer i1 = Practice.safeParse("123");
        Integer i2 = Practice.safeParse("abc");
        Integer i3 = Practice.safeParse("123.45");
        Integer i4 = Practice.safeParse("123,45");
        Integer i5 = Practice.safeParse("-498321");

        test("safeParse1", i1 != null && i1 == 123);
        test("safeParse2", i2 == null);
        test("safeParse3", i3 == null);
        test("safeParse4", i4 == null);
        test("safeParse5", i5 != null && i5 == -498321);

        System.out.println();
    }

    private static void testRemoveDuplicates() {
        ArrayList<Integer> input = new ArrayList<>();
        input.add(4);
        input.add(1);
        input.add(2);
        input.add(1);
        input.add(1);
        input.add(2);
        input.add(1);
        input.add(3);
        input.add(3);

        ArrayList<Integer> output = Practice.removeDuplicates(input);

        ArrayList<Integer> correctOutput = new ArrayList<>();
        correctOutput.add(4);
        correctOutput.add(1);
        correctOutput.add(2);
        correctOutput.add(3);

        test("removeDuplicates1", output != null && output.equals(correctOutput));

        System.out.println();
    }

    public static void main(String[] args) {
        testTriangular();
        testCountOccurrences();
        testAverage();
        testContainsName();
        testSafeParse();
        testRemoveDuplicates();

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
