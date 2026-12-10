package com.mycompany.minicomputer;

public class Phase2Test {
    public static void main(String[] args) {
        Storage hdd = new HDD("Disk", 100);
        Storage ssd = new SSD("Fast disk", 200);
        check(!hdd.readData(1), "Empty storage cannot be read");
        check(!hdd.writeData(-1), "Negative data rejected");
        check(!hdd.writeData(101), "Excess capacity rejected");
        check(hdd.writeData(10) && hdd.readData(10), "HDD read/write");
        check(!hdd.readData(11), "Read limit");
        check(hdd.getUsedCapacity() == 10 && hdd.getAvailableCapacity() == 90, "Capacity");
        check(hdd.removeData(5) && !hdd.removeData(6), "Removal");
        check(ssd.storeData(10) && ssd.readData(10), "SSD read/write");
        check(ssd.getReadSpeed() > hdd.getReadSpeed(), "Storage speed difference");
        CPU cpu = new CPU("Original", 4, 2.5);
        Ram ram = new Ram(8);
        Computer pc = new Computer("Test", cpu, ram, hdd);
        pc.powerOn();
        check(!pc.replaceCPU(new CPU("New", 8, 3.0)), "CPU locked while on");
        check(!pc.replaceRam(new Ram(16)), "RAM locked while on");
        check(!pc.replaceStorage(ssd), "Storage locked while on");
        check(pc.getStorage() == hdd && pc.getRam() == ram && pc.getCpu() == cpu, "Old hardware preserved");
        pc.shutDown();
        check(pc.replaceCPU(new CPU("New", 8, 3.0)), "CPU upgrade");
        check(pc.replaceRam(new Ram(16)), "RAM upgrade");
        check(pc.replaceStorage(ssd), "Storage upgrade");
        check(pc.getStorage() == ssd && pc.getRam().getTotalCapacity() == 16, "New hardware");
        check(!pc.getRam().allocateMemory(-1) && !pc.getRam().allocateMemory(17), "RAM validation");
        check(pc.getRam().allocateMemory(16) && pc.getRam().releaseMemory(16), "RAM operations");
        Connectable keyboard = new Keyboard("Keys");
        Connectable printer = new Printer("Print");
        check(pc.connectDevice(keyboard) && pc.connectDevice(printer), "Connect devices");
        check(keyboard.isConnected() && printer.isConnected(), "Connection state");
        check(!pc.connectDevice(new Printer("keys")), "Duplicate rejected");
        pc.displayConnectedDevices();
        check(pc.disconnectDevice("Keys") && !keyboard.isConnected(), "Disconnect");
        check(!pc.disconnectDevice("Keys"), "Missing device rejected");
        check(pc.connectDevice(keyboard), "Reconnect");
        check(!pc.replaceStorage(null), "Null hardware rejected");
        System.out.println("All Phase 2 checks passed.");
    }

    private static void check(boolean condition, String message) {
        if (!condition)
            throw new AssertionError(message);
    }
}
