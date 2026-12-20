public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("invalid capacity");
        }
        lockers = new Locker[capacity];
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalArgumentException("locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker findLocker(String name) {
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (!current.isFree() && current.getOwner().getName().equals(name)) {
                return current;
            }
        }
        return null;
    }

    public String put(Student student) {
        if (student == null) return "Error: invalid student";
        String name = student.getName();
        if (findLocker(name) != null) {
            return "Error: " + name + " already has a locker";
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                // Equal sizes keep the earlier, lower-numbered locker.
                if (best == null || current.getSize() < best.getSize()) {
                    best = current;
                }
            }
        }
        if (best == null) return "Error: no free locker for " + name;
        best.put(student);
        return name + " -> locker " + best.getNumber() + " (" + best.getSize() + " l)";
    }

    public String take(String name) {
        Locker locker = findLocker(name);
        if (locker == null) return "Error: " + name + " has no locker";
        locker.take();
        return name + " took the bag from locker " + locker.getNumber();
    }

    public String where(String name) {
        Locker locker = findLocker(name);
        if (locker == null) return "Error: " + name + " has no locker";
        return name + ": locker " + locker.getNumber();
    }

    private String describe(Locker locker) {
        String line = "Locker " + locker.getNumber() + " (" + locker.getSize() + " l): ";
        if (locker.isFree()) return line + "free";
        Student owner = locker.getOwner();
        return line + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }

    public String status() {
        String result = "";
        for (int i = 0; i < count; i++) {
            result += describe(lockers[i]) + "\n";
        }
        return result;
    }

    public String report() {
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bags = 0;
        int empty = 0;
        String result = "";
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            result += describe(current);
            if (current.isFree()) {
                freeVolume += current.getSize();
            } else {
                occupied++;
                occupiedVolume += current.getSize();
                bags += current.getOwner().getBagSize();
                empty += current.getEmptySpace();
                result += ", empty " + current.getEmptySpace() + " l";
            }
            result += "\n";
        }
        result += "Occupied lockers: " + occupied + " of " + count + "\n";
        result += "Free volume: " + freeVolume + " l\n";
        result += "Occupied volume: " + occupiedVolume + " l (bags "
                + bags + " l, empty " + empty + " l)\n";
        return result;
    }
}
