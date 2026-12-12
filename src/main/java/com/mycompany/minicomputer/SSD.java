package com.mycompany.minicomputer;

public class SSD extends Storage {
    public SSD(String deviceName, int totalCapacity) {
        super(deviceName, totalCapacity);
    }

    @Override
    public int getReadSpeed() {
        return 550;
    }

    @Override
    public int getWriteSpeed() {
        return 500;
    }

    @Override
    public boolean readData(int amount) {
        if (amount <= 0 || amount > getUsedCapacity())
            return false;
        System.out.println("SSD reading " + amount + " GB at " + getReadSpeed() + " MB/s");
        return true;
    }

    @Override
    public boolean writeData(int amount) {
        if (storeData(amount)) {
            System.out.println("SSD writing " + amount + " GB at " + getWriteSpeed() + " MB/s");
            return true;
        }
        return false;
    }
}
