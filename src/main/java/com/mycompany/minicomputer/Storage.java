package com.mycompany.minicomputer;

public class Storage {
    private String deviceName;
    private int totalCapacity;
    private int usedCapacity;

    public Storage(String deviceName, int totalCapacity) {
        this.deviceName = deviceName;
        if (totalCapacity > 0)
            this.totalCapacity = totalCapacity;
        else
            this.totalCapacity = 1;
        usedCapacity = 0;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedCapacity() {
        return usedCapacity;
    }

    public int getAvailableCapacity() {
        return totalCapacity - usedCapacity;
    }

    public boolean storeData(int amount) {
        if (amount > 0 && amount <= getAvailableCapacity()) {
            usedCapacity = usedCapacity + amount;
            return true;
        }
        return false;
    }

    public boolean removeData(int amount) {
        if (amount > 0 && amount <= usedCapacity) {
            usedCapacity = usedCapacity - amount;
            return true;
        }
        return false;
    }

    public void displaySpecifications() {
        System.out.println("===== Storage =====");
        System.out.println("Device: " + deviceName);
        System.out.println("Total Capacity: " + totalCapacity + " GB");
        System.out.println("Used Capacity: " + usedCapacity + " GB");
        System.out.println("Available Capacity: " + getAvailableCapacity() + " GB");
    }
}
