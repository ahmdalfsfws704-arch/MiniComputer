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
        #reserveCapacity(int amount) boolean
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
        -showResult(boolean success, String good, String bad) void$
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
