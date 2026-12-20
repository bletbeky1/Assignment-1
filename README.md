# Gym locker assignment

Java console program for OOP Assignment 1. All six source files are in src. No external libraries are required.

## Run

Open src in IntelliJ or compile from the repository root with a JDK.

```
javac -d out src/*.java
java -cp out Main
```

Start Main again for an empty room. The six capacities in liters are 10, 20, 20, 30, 50 and 80. Names are single words and case sensitive.

- Task 1 — enter `status` before placing any bags.
- Task 2 — try `put Aliya 15`, `put Dias 25`, `take Aliya` and `status`.
- Task 3 — use `where Dias` and `report`. Enter `exit` to stop.
- Task 4 — run `java -cp out Task4` and type six digits locally.
- Task 5 — run `java -cp out Task5` to compare expected and actual results for 16 checks.

LockerRoom selects the smallest available locker that fits. If two sizes match, the lower locker number wins. Locker tracks the owner and unused space. Student validates the bag size.
