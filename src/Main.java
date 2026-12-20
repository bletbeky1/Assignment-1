import java.util.Scanner;

public class Main {
    public static LockerRoom createRoom() {
        int[] sizes = {10, 20, 20, 30, 50, 80};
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
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.equals("exit")) break;
            if (line.isEmpty()) continue;

            // Task 1: read a count on one line and the sizes on the next.
            if (room == null && line.matches("[+-]?[0-9]+")) {
                try {
                    int count = Integer.parseInt(line);
                    if (count <= 0) {
                        System.out.println("Error: invalid capacity");
                        continue;
                    }
                    if (!scanner.hasNextLine()) {
                        System.out.println("Error: missing locker sizes");
                        break;
                    }
                    String[] sizes = scanner.nextLine().trim().split("\\s+");
                    if (sizes.length != count) {
                        System.out.println("Error: expected " + count + " locker sizes");
                        continue;
                    }
                    LockerRoom newRoom = new LockerRoom(count);
                    for (String size : sizes) {
                        newRoom.addLocker(Integer.parseInt(size));
                    }
                    room = newRoom;
                    System.out.print(room.status());
                } catch (NumberFormatException e) {
                    System.out.println("Error: invalid number");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                continue;
            }

            // A command on the first line uses the standard six lockers.
            if (room == null) room = createRoom();
            System.out.println(command(room, line));
        }
        scanner.close();
    }
}
