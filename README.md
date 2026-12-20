# Gym locker assignment

Java console program for OOP Assignment 1. All six source files are in src. No external libraries are required.

## Run

Open src in IntelliJ or compile from the repository root with a JDK.

```
javac -d out src/*.java
java -cp out Main
```

Start Main and enter the number of lockers on the first line and their sizes in liters on the second line. For example, use the following input for Task 1.

```
6
10 20 20 30 50 80
```

The program prints the lockers automatically. If the setup is invalid, enter the count and sizes again. To start a new room after a successful setup, restart Main. Names are single words and case sensitive.

- Task 2 — try `put Aliya 15`, `put Dias 25`, `take Aliya` and `status`.
- Task 3 — use `where Dias` and `report`. Enter `exit` to stop.
- Task 4 — run `java -cp out Task4` and type six digits locally.
- Task 5 — run `java -cp out Task5` to compare expected and actual results for 16 checks.

LockerRoom selects the smallest available locker that fits. If two sizes match, the lower locker number wins. Locker tracks the owner and unused space. Student validates the bag size.
