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
        System.out.printf("SSD read: %d GB in %.2f simulated seconds%n",
                amount, amount * 1024.0 / getReadSpeed());
        return true;
    }

    @Override
    public boolean writeData(int amount) {
        if (!reserveCapacity(amount))
            return false;
        System.out.printf("SSD write: %d GB in %.2f simulated seconds%n",
                amount, amount * 1024.0 / getWriteSpeed());
        return true;
    }
}
