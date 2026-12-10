package com.mycompany.minicomputer;

public class Printer implements Connectable {
    private String name;
    private boolean connected;

    public Printer(String name) {
        this.name = name;
        connected = false;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    @Override
    public void connect() {
        if (!connected) {
            connected = true;
            System.out.println(name + ": Printer ready to print.");
        }
    }

    @Override
    public void disconnect() {
        if (connected) {
            connected = false;
            System.out.println(name + ": Printer offline.");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Printer: " + name + " - " + (connected ? "Connected" : "Disconnected"));
    }
}
