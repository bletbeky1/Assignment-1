public class Task5 {
    private static int passed = 0;
    private static int total = 0;

    private static void check(String input, String expected, String actual) {
        total++;
        System.out.println("Test " + total + " | " + input);
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + actual);
        if (expected.equals(actual)) {
            passed++;
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
    }

    private static void test(LockerRoom room, String input, String expected) {
        check(input, expected, Main.command(room, input));
    }

    public static void main(String[] args) {
        LockerRoom room = Main.createRoom(new int[] {10, 20, 20, 30, 50, 80});
        test(room, "put Aliya 15", "Aliya -> locker 2 (20 l)");
        test(room, "put Erlan 18", "Erlan -> locker 3 (20 l)");
        test(room, "put Aliya 5", "Error: Aliya already has a locker");
        test(room, "put Dias 30", "Dias -> locker 4 (30 l)");
        test(room, "put Timur 90", "Error: no free locker for Timur");
        test(room, "take Bob", "Error: Bob has no locker");
        test(room, "take Aliya", "Aliya took the bag from locker 2");
        test(room, "where Dias", "Dias: locker 4");
        test(room, "put Alex 20", "Alex -> locker 2 (20 l)");
        test(room, "put Bob 120", "Error: a bag must have 1-100 l");
        test(room, "put Bob abc", "Error: invalid number");
        test(room, "put Bob", "Error: invalid command");
        test(room, "where Aliya", "Error: Aliya has no locker");
        test(room, "report", "Locker 1 (10 l): free\n"
                + "Locker 2 (20 l): Alex, bag 20 l, empty 0 l\n"
                + "Locker 3 (20 l): Erlan, bag 18 l, empty 2 l\n"
                + "Locker 4 (30 l): Dias, bag 30 l, empty 0 l\n"
                + "Locker 5 (50 l): free\nLocker 6 (80 l): free\n"
                + "Occupied lockers: 3 of 6\nFree volume: 140 l\n"
                + "Occupied volume: 70 l (bags 68 l, empty 2 l)");

        LockerRoom small = new LockerRoom(2);
        String result = "accepted";
        try {
            small.addLocker(0);
        } catch (IllegalArgumentException e) {
            result = "Error: " + e.getMessage();
        }
        check("addLocker(0)", "Error: a locker size must be 1-100", result);
        small.addLocker(50);
        small.addLocker(20);
        test(small, "put Ana 15", "Ana -> locker 2 (20 l)");
        System.out.println("Passed: " + passed + "/" + total);
        if (passed != total) throw new AssertionError("Some tests failed");
    }
}
