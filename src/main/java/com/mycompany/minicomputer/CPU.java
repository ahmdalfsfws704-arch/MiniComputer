package com.mycompany.minicomputer;

public class CPU {
    private int cores;
    private double clockSpeed;
    private int accumulator;
    private int programCounter;
    private String model;

    public CPU(String model, int cores, double clockSpeed) {
        if (cores > 0)
            this.cores = cores;
        else
            this.cores = 1;
        if (clockSpeed > 0 && clockSpeed <= Double.MAX_VALUE)
            this.clockSpeed = clockSpeed;
        else
            this.clockSpeed = 1.0;
        this.model = model;
        this.accumulator = 0;
        this.programCounter = 0;
    }

    public void setCores(int cores) {
        if (cores > 0)
            this.cores = cores;
    }

    public void setClockSpeed(double clockSpeed) {
        if (clockSpeed > 0 && clockSpeed <= Double.MAX_VALUE)
            this.clockSpeed = clockSpeed;
    }

    public void setAccumulator(int accumulator) {
        this.accumulator = accumulator;
    }

    public void setProgramCounter(int programCounter) {
        if (programCounter >= 0)
            this.programCounter = programCounter;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getCores() {
        return cores;
    }

    public double getClockSpeed() {
        return clockSpeed;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public String getModel() {
        return model;
    }

    public void displaySpecifications() {
        System.out.println("===== CPU Specifications =====");
        System.out.println("Model: " + this.getModel());
        System.out.println("Cores: " + this.getCores());
        System.out.println("Clock Speed: " + this.getClockSpeed() + " GHz");
        System.out.println("Accumulator: " + this.getAccumulator());
        System.out.println("Program Counter: " + getProgramCounter());
    }

    public void resetRegisters() {
        this.accumulator = 0;
        this.programCounter = 0;
    }
}
