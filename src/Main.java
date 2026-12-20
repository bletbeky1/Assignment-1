import java.util.Scanner;

public class Main {
    public static LockerRoom createRoom(int[] sizes) {
        LockerRoom room = new LockerRoom(sizes.length);
        for (int size : sizes) {
            room.addLocker(size);
        }
        return room;
    }

    public static String command(LockerRoom room, String line) {
        String[] words = line.trim().split("\\s+");
        try {
            if (words[0].equals("put") && words.length == 3) {
                int size = Integer.parseInt(words[2]);
                return room.put(new Student(words[1], size));
            }
            if (words[0].equals("take") && words.length == 2) {
                return room.take(words[1]);
            }
            if (words[0].equals("where") && words.length == 2) {
                return room.where(words[1]);
            }
            if (line.trim().equals("status")) return room.status().trim();
            if (line.trim().equals("report")) return room.report().trim();
            return "Error: invalid command";
        } catch (NumberFormatException e) {
            return "Error: invalid number";
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = null;

        // Task 1: enter the count, then a line of locker sizes.
        while (room == null && scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;
            if (line.equals("exit")) return;

            try {
                int count = Integer.parseInt(line);
                if (count <= 0) {
                    System.out.println("Error: invalid capacity");
                    continue;
                }
                if (!scanner.hasNextLine()) {
                    System.out.println("Error: missing locker sizes");
                    return;
                }
                String[] values = scanner.nextLine().trim().split("\\s+");
                if (values.length != count) {
                    System.out.println("Error: expected " + count + " locker sizes");
                    continue;
                }

                int[] sizes = new int[count];
                for (int i = 0; i < count; i++) {
                    sizes[i] = Integer.parseInt(values[i]);
                }
                room = createRoom(sizes);
                System.out.print(room.status());
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid number");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // Tasks 2 and 3 use the room entered above.
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.equals("exit")) break;
            if (!line.isEmpty()) System.out.println(command(room, line));
        }
        scanner.close();
    }
}
