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
        System.out.printf("HDD read: %d GB in %.2f simulated seconds%n",
                amount, amount * 1024.0 / getReadSpeed());
        return true;
    }

    @Override
    public boolean writeData(int amount) {
        if (!reserveCapacity(amount))
            return false;
        System.out.printf("HDD write: %d GB in %.2f simulated seconds%n",
                amount, amount * 1024.0 / getWriteSpeed());
        return true;
    }
}
