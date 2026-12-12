# MiniComputer — Phase 2 UML

```mermaid
classDiagram
    class Computer {
        -String name
        -CPU cpu
        -Ram ram
        -Storage storage
        -boolean poweredOn
        -ArrayList~Connectable~ devices
        +Computer(String name, CPU cpu, Ram ram, Storage storage)
        +getName() String
        +getCpu() CPU
        +getRam() Ram
        +getStorage() Storage
        +isPoweredOn() boolean
        +powerOn() void
        +shutDown() void
        +displayPowerStatus() void
        +displaySpecifications() void
        +replaceCPU(CPU newCPU) boolean
        +replaceRam(Ram newRam) boolean
        +replaceStorage(Storage newStorage) boolean
        +connectDevice(Connectable device) boolean
        +disconnectDevice(String name) boolean
        +displayConnectedDevices() void
    }
    class CPU {
        -String model
        -int cores
        -double clockSpeed
        -int accumulator
        -int programCounter
        +CPU(String model, int cores, double clockSpeed)
        +getModel() String
        +getCores() int
        +getClockSpeed() double
        +getAccumulator() int
        +getProgramCounter() int
        +setModel(String model) void
        +setCores(int cores) void
        +setClockSpeed(double clockSpeed) void
        +setAccumulator(int accumulator) void
        +setProgramCounter(int programCounter) void
        +displaySpecifications() void
        +resetRegisters() void
    }
    class Ram {
        -int totalCapacity
        -int usedMemory
        +Ram(int totalCapacity)
        +getTotalCapacity() int
        +getUsedMemory() int
        +getAvailableMemory() int
        +allocateMemory(int amount) boolean
        +releaseMemory(int amount) boolean
        +displaySpecifications() void
    }
    class Storage {
        <<abstract>>
        -String deviceName
        -int totalCapacity
        -int usedCapacity
        +Storage(String deviceName, int totalCapacity)
        +getDeviceName() String
        +getTotalCapacity() int
        +getUsedCapacity() int
        +getAvailableCapacity() int
        +storeData(int amount) boolean
        +removeData(int amount) boolean
        +displaySpecifications() void
        +readData(int amount) boolean*
        +writeData(int amount) boolean*
        +getReadSpeed() int*
        +getWriteSpeed() int*
    }
    class HDD {
        +HDD(String deviceName, int totalCapacity)
        +readData(int amount) boolean
        +writeData(int amount) boolean
        +getReadSpeed() int
        +getWriteSpeed() int
    }
    class SSD {
        +SSD(String deviceName, int totalCapacity)
        +readData(int amount) boolean
        +writeData(int amount) boolean
        +getReadSpeed() int
        +getWriteSpeed() int
    }
    class Connectable {
        <<interface>>
        +getName() String
        +isConnected() boolean
        +connect() void
        +disconnect() void
        +displayInfo() void
    }
    class Keyboard {
        -String name
        -boolean connected
        +Keyboard(String name)
        +getName() String
        +isConnected() boolean
        +connect() void
        +disconnect() void
        +displayInfo() void
    }
    class Printer {
        -String name
        -boolean connected
        +Printer(String name)
        +getName() String
        +isConnected() boolean
        +connect() void
        +disconnect() void
        +displayInfo() void
    }
    class MiniComputer {
        +main(String[] args) void$
        -displayMenu() void$
        -createCPU(Scanner input) CPU$
        -createStorage(Scanner input) Storage$
        -connectPeripheral(Scanner input, Computer pc) void$
        -canUpgrade(Computer pc) boolean$
        -readInt(Scanner input, String prompt) int$
        -readPositiveInt(Scanner input, String prompt) int$
        -readName(Scanner input, String prompt) String$
    }
    Computer o-- "1" CPU
    Computer o-- "1" Ram
    Computer o-- "1" Storage
    Computer o-- "0..*" Connectable
    Storage <|-- HDD
    Storage <|-- SSD
    Connectable <|.. Keyboard
    Connectable <|.. Printer
    MiniComputer ..> Computer
    MiniComputer ..> CPU
    MiniComputer ..> Ram
    MiniComputer ..> HDD
    MiniComputer ..> SSD
    MiniComputer ..> Keyboard
    MiniComputer ..> Printer
```

Open this file on GitHub to view the rendered class diagram. Aggregation represents replaceable hardware and removable peripheral references.

## OOP Design

- Inheritance: HDD and SSD extend Storage.
- Abstraction: Storage is an abstract class with readData and writeData methods.
- Interface: Keyboard and Printer implement Connectable.
- Polymorphism: Computer uses Storage and ArrayList<Connectable> to work with different devices.
- Hardware replacement is allowed only when the computer is off. Replacing storage does not copy old data.
- HDD and SSD show different simulated read/write speeds. Data is represented by its size, not actual files.

## Console demonstration

1. Write and read data (8, 11) using HDD and SSD and compare their displayed speeds.
2. Try to replace hardware while the computer is on. Shut it down and try again (12–14).
3. Connect, display and disconnect devices (15–17).
4. Check RAM allocation and release (5, 6) and try invalid amounts.
