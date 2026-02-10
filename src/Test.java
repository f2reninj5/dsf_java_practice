import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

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
        ArrayList<String> words = new ArrayList<>(Arrays.asList("a", "b", "a", "c", "b", "a", "c", "b", "a", "a", "a"));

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
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(4, 1, 2, 1, 1, 2, 1, 3, 3));
        ArrayList<Integer> output = Practice.removeDuplicates(input);
        ArrayList<Integer> correctOutput = new ArrayList<>(Arrays.asList(4, 1, 2, 3));

        test("removeDuplicates1", output != null && output.equals(correctOutput));

        System.out.println();
    }

    private static void testEvensUpTo() {
        ArrayList<Integer> output1 = Practice.evensUpTo(10);
        ArrayList<Integer> correctOutput1 = new ArrayList<>(Arrays.asList(2, 4, 6, 8, 10));

        ArrayList<Integer> output2 = Practice.evensUpTo(1);
        ArrayList<Integer> correctOutput2 = new ArrayList<>();

        ArrayList<Integer> output3 = Practice.evensUpTo(2);
        ArrayList<Integer> correctOutput3 = new ArrayList<>(List.of(2));

        test("evensUpTo1", output1 != null && output1.equals(correctOutput1));
        test("evensUpTo2", output2 != null && output2.equals(correctOutput2));
        test("evensUpTo3", output3 != null && output3.equals(correctOutput3));

        System.out.println();
    }

    public static void main(String[] args) {
        testTriangular();
        testCountOccurrences();
        testAverage();
        testContainsName();
        testSafeParse();
        testRemoveDuplicates();
        testEvensUpTo();
    }
}
