package com.mycompany.minicomputer;

public class Ram {
    private int totalCapacity;
    private int usedMemory;

    public Ram(int totalCapacity) {
        if (totalCapacity > 0)
            this.totalCapacity = totalCapacity;
        else
            this.totalCapacity = 1;
        usedMemory = 0;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedMemory() {
        return usedMemory;
    }

    public int getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

    public boolean allocateMemory(int amount) {
        if (amount > 0 && amount <= getAvailableMemory()) {
            usedMemory = usedMemory + amount;
            return true;
        }
        return false;
    }

    public boolean releaseMemory(int amount) {
        if (amount > 0 && amount <= usedMemory) {
            usedMemory = usedMemory - amount;
            return true;
        }
        return false;
    }

    public void displaySpecifications() {
        System.out.println("===== RAM =====");
        System.out.println("Total Memory: " + totalCapacity + " GB");
        System.out.println("Used Memory: " + usedMemory + " GB");
        System.out.println("Available Memory: " + getAvailableMemory() + " GB");
    }
}
