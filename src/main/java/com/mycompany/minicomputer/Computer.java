package com.mycompany.minicomputer;

import java.util.ArrayList;

public class Computer {
    private String name;
    private CPU cpu;
    private Ram ram;
    private Storage storage;
    private boolean poweredOn;
    private ArrayList<Connectable> devices;

    public Computer(String name, CPU cpu, Ram ram, Storage storage) {
        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        poweredOn = false;
        devices = new ArrayList<>();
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

    public boolean replaceCPU(CPU newCPU) {
        if (poweredOn || newCPU == null)
            return false;
        cpu = newCPU;
        return true;
    }

    public boolean replaceRam(Ram newRam) {
        if (poweredOn || newRam == null)
            return false;
        ram = newRam;
        return true;
    }

    public boolean replaceStorage(Storage newStorage) {
        if (poweredOn || newStorage == null)
            return false;
        storage = newStorage;
        return true;
    }

    public boolean connectDevice(Connectable device) {
        if (device == null || device.isConnected())
            return false;
        if (device.getName() == null || device.getName().trim().isEmpty())
            return false;
        for (int i = 0; i < devices.size(); i++) {
            Connectable existing = devices.get(i);
            if (existing.getName().equalsIgnoreCase(device.getName()))
                return false;
        }
        device.connect();
        devices.add(device);
        return true;
    }

    public boolean disconnectDevice(String name) {
        for (int i = 0; i < devices.size(); i++) {
            Connectable device = devices.get(i);
            if (device.getName().equalsIgnoreCase(name)) {
                device.disconnect();
                devices.remove(i);
                return true;
            }
        }
        return false;
    }

    public void displayConnectedDevices() {
        System.out.println("===== Connected Devices =====");
        if (devices.isEmpty())
            System.out.println("No devices connected.");
        for (int i = 0; i < devices.size(); i++) {
            Connectable device = devices.get(i);
            device.displayInfo();
        }
    }

    public void displaySpecifications() {
        System.out.println("Computer: " + name);
        displayPowerStatus();
        cpu.displaySpecifications();
        ram.displaySpecifications();
        storage.displaySpecifications();
        displayConnectedDevices();
    }
}
