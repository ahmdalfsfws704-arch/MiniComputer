# MiniComputer — Phase 2

Java 21 / Maven console simulator. This branch extends Phase 1; the original submission remains on main.

## Run
Open pom.xml as a Maven project in NetBeans and run MiniComputer, or use:
```sh
mvn compile
java -cp target/classes com.mycompany.minicomputer.MiniComputer
```

## Design
- **Inheritance and abstraction:** Storage retains the original private capacity state and validation; HDD and SSD extend it and override abstract read/write and speed methods.
- **Runtime polymorphism:** Computer keeps a Storage reference. Menu calls to readData/writeData dispatch to the actual disk implementation. Computer manages peripherals using ArrayList<Connectable>; calls to connect, disconnect and displayInfo dispatch to Keyboard or Printer.
- **Hardware rules:** CPU, RAM and storage replacements are allowed only while powered off. A replacement is a fresh module; old data/memory is not transferred. Menu actions use the current hardware through Computer getters.
- **Simulation:** HDD rates are 150/120 MB/s and SSD rates are 550/500 MB/s (illustrative read/write rates, not real benchmarking). Data amounts are modeled as capacity, not actual files. Reading does not change capacity. No real sleeping or hardware access is performed.
- **Phase 1 compatibility:** Power control, specifications, RAM allocation/release, storage capacity, store/remove and validation remain available.
- No Phase 3 program execution or custom exceptions are implemented.

See [updated UML](UML.md).

## Console demonstration
1. Start a custom computer with HDD (or default SSD), write 5 GB using option 8 and read 5 GB using option 11.
2. Power on (1), attempt replacement (12/13/14): the simulator rejects it.
3. Shut down (2), replace storage (14) with SSD; write/read 5 GB and compare printed simulated times.
4. Replace RAM (13) and CPU (12); display specifications (3) and allocate/release RAM (5/6).
5. Connect Keyboard and Printer (15), list them (17), disconnect one by name (16), list again.
6. Try negative or oversized amounts; the simulator rejects them.

## Standalone regression test
```sh
mvn test-compile
java -cp target/classes:target/test-classes com.mycompany.minicomputer.Phase2Test
```
On Windows use a semicolon instead of a colon in the classpath. The test has no external testing dependencies.
