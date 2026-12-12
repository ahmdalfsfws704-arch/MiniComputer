package com.mycompany.minicomputer;

public class HDD extends Storage {
    public HDD(String deviceName, int totalCapacity) {
        super(deviceName, totalCapacity);
    }

    @Override
    public int getReadSpeed() {
        return 150;
    }

    @Override
    public int getWriteSpeed() {
        return 120;
    }

    @Override
    public boolean readData(int amount) {
        if (amount <= 0 || amount > getUsedCapacity())
            return false;
        System.out.println("HDD reading " + amount + " GB at " + getReadSpeed() + " MB/s");
        return true;
    }

    @Override
    public boolean writeData(int amount) {
        if (storeData(amount)) {
            System.out.println("HDD writing " + amount + " GB at " + getWriteSpeed() + " MB/s");
            return true;
        }
        return false;
    }
}
