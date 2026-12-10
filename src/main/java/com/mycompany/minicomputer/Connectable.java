package com.mycompany.minicomputer;

public interface Connectable {
    String getName();
    boolean isConnected();
    void connect();
    void disconnect();
    void displayInfo();
}
