package com.mycompany.minicomputer;

public class Computer {
    private String name;
    private CPU cpu;
    private Ram ram;
    private Storage storage;
    private boolean poweredOn;

    public Computer(String name, CPU cpu, Ram ram, Storage storage) {
        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        poweredOn = false;
    }

    public String getName() {
        return name;
    }

    public CPU getCpu() {
        return cpu;
    }

    public Ram getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public void powerOn() {
        poweredOn = true;
    }

    public void shutDown() {
        poweredOn = false;
    }

    public void displayPowerStatus() {
        if (poweredOn)
            System.out.println("Power: ON");
        else
            System.out.println("Power: OFF");
    }

    public void displaySpecifications() {
        System.out.println("Computer: " + name);
        displayPowerStatus();
        cpu.displaySpecifications();
        ram.displaySpecifications();
        storage.displaySpecifications();
    }
}
