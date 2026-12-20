import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your 6-digit barcode:");
        while (scanner.hasNextLine()) {
            String barcode = scanner.nextLine().trim();
            if (!barcode.matches("[0-9]{6}")) {
                System.out.println("Error: barcode must contain 6 digits");
                continue;
            }
            LockerRoom room = Main.createRoom(new int[] {10, 20, 20, 30, 50, 80});
            for (int i = 0; i < 6; i++) {
                int digit = barcode.charAt(i) - '0';
                int bagSize = (digit + 1) * 5;
                String name = "S" + (i + 1);
                System.out.println(room.put(new Student(name, bagSize)));
            }
            System.out.println(room.take("S2"));
            System.out.println(room.take("S5"));
            System.out.println(room.put(new Student("S7", 40)));
            System.out.println(room.put(new Student("S8", 15)));
            System.out.print(room.report());
            break;
        }
        scanner.close();
    }
}
