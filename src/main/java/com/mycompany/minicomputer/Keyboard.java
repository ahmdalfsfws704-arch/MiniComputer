package com.mycompany.minicomputer;

public class Keyboard implements Connectable {
    private String name;
    private boolean connected;

    public Keyboard(String name) {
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
            System.out.println(name + ": Keyboard input enabled.");
        }
    }

    @Override
    public void disconnect() {
        if (connected) {
            connected = false;
            System.out.println(name + ": Keyboard input disabled.");
        }
    }

    @Override
    public void displayInfo() {
        if (connected)
            System.out.println("Keyboard: " + name + " - Connected");
        else
            System.out.println("Keyboard: " + name + " - Disconnected");
    }
}
