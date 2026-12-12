package com.mycompany.minicomputer;

import java.util.Scanner;

public class MiniComputer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int setup;
        do {
            System.out.println("1. Use default computer");
            System.out.println("2. Create custom computer");
            setup = readInt(input, "Choose:");
        } while (setup != 1 && setup != 2);

        Computer pc;
        if (setup == 1) {
            CPU cpu = new CPU("Intel Core i7", 8, 3.5);
            Ram ram = new Ram(16);
            Storage storage = new SSD("SSD", 512);
            pc = new Computer("My Computer", cpu, ram, storage);
        } else {
            String name = readName(input, "Enter computer name:");
            CPU cpu = createCPU(input);
            int ramSize = readPositiveInt(input, "Enter RAM capacity in GB:");
            Ram ram = new Ram(ramSize);
            Storage storage = createStorage(input);
            pc = new Computer(name, cpu, ram, storage);
        }

        int choice;
        do {
            displayMenu();
            choice = readInt(input, "Choose:");
            int amount;
            switch (choice) {
                case 1:
                    pc.powerOn();
                    pc.displayPowerStatus();
                    break;
                case 2:
                    pc.shutDown();
                    pc.displayPowerStatus();
                    break;
                case 3:
                    pc.displaySpecifications();
                    break;
                case 4:
                    pc.getRam().displaySpecifications();
                    break;
                case 5:
                    amount = readInt(input, "Enter memory to allocate in GB:");
                    if (pc.getRam().allocateMemory(amount))
                        System.out.println("Memory allocated.");
                    else
                        System.out.println("Invalid amount or not enough memory.");
                    break;
                case 6:
                    amount = readInt(input, "Enter memory to release in GB:");
                    if (pc.getRam().releaseMemory(amount))
                        System.out.println("Memory released.");
                    else
                        System.out.println("Invalid amount to release.");
                    break;
                case 7:
                    pc.getStorage().displaySpecifications();
                    break;
                case 8:
                    amount = readInt(input, "Enter data size to write in GB:");
                    if (pc.getStorage().writeData(amount))
                        System.out.println("Data stored.");
                    else
                        System.out.println("Invalid amount or not enough storage.");
                    break;
                case 9:
                    amount = readInt(input, "Enter data size to remove in GB:");
                    if (pc.getStorage().removeData(amount))
                        System.out.println("Data removed.");
                    else
                        System.out.println("Invalid amount to remove.");
                    break;
                case 10:
                    pc.displayPowerStatus();
                    break;
                case 11:
                    amount = readInt(input, "Enter data size to read in GB:");
                    if (pc.getStorage().readData(amount))
                        System.out.println("Data read.");
                    else
                        System.out.println("Invalid amount or not enough stored data.");
                    break;
                case 12:
                    if (canUpgrade(pc)) {
                        CPU newCPU = createCPU(input);
                        if (pc.replaceCPU(newCPU))
                            System.out.println("CPU replaced.");
                        else
                            System.out.println("Replacement failed.");
                    }
                    break;
                case 13:
                    if (canUpgrade(pc)) {
                        int size = readPositiveInt(input, "Enter new RAM capacity in GB:");
                        Ram newRam = new Ram(size);
                        if (pc.replaceRam(newRam))
                            System.out.println("RAM replaced.");
                        else
                            System.out.println("Replacement failed.");
                    }
                    break;
                case 14:
                    if (canUpgrade(pc)) {
                        Storage newStorage = createStorage(input);
                        if (pc.replaceStorage(newStorage))
                            System.out.println("Storage replaced. Old data is not transferred.");
                        else
                            System.out.println("Replacement failed.");
                    }
                    break;
                case 15:
                    connectPeripheral(input, pc);
                    break;
                case 16:
                    String deviceName = readName(input, "Enter connected device name:");
                    if (pc.disconnectDevice(deviceName))
                        System.out.println("Device disconnected.");
                    else
                        System.out.println("Device not found.");
                    break;
                case 17:
                    pc.displayConnectedDevices();
                    break;
                case 0:
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        input.close();
    }

    private static void displayMenu() {
        System.out.println("===== Main Menu =====");
        System.out.println("1. Power on");
        System.out.println("2. Shut down");
        System.out.println("3. Display computer specifications");
        System.out.println("4. Display RAM");
        System.out.println("5. Allocate RAM");
        System.out.println("6. Release RAM");
        System.out.println("7. Display storage");
        System.out.println("8. Write data");
        System.out.println("9. Remove data");
        System.out.println("10. Display power status");
        System.out.println("11. Read data");
        System.out.println("12. Replace CPU");
        System.out.println("13. Replace RAM");
        System.out.println("14. Replace storage");
        System.out.println("15. Connect peripheral");
        System.out.println("16. Disconnect peripheral");
        System.out.println("17. Display connected devices");
        System.out.println("0. Exit");
    }

    private static CPU createCPU(Scanner input) {
        String model = readName(input, "Enter CPU model:");
        int cores = readPositiveInt(input, "Enter number of cores:");
        double speed;
        do {
            System.out.println("Enter clock speed in GHz:");
            if (input.hasNextDouble()) {
                speed = input.nextDouble();
                input.nextLine();
            } else {
                input.nextLine();
                speed = 0;
            }
            if (!Double.isFinite(speed) || speed <= 0)
                System.out.println("Enter a positive finite speed.");
        } while (!Double.isFinite(speed) || speed <= 0);
        return new CPU(model, cores, speed);
    }

    private static Storage createStorage(Scanner input) {
        int type;
        do {
            type = readInt(input, "Storage type: 1. HDD  2. SSD");
        } while (type != 1 && type != 2);
        String name = readName(input, "Enter storage name:");
        int size = readPositiveInt(input, "Enter storage capacity in GB:");
        if (type == 1)
            return new HDD(name, size);
        return new SSD(name, size);
    }

    private static void connectPeripheral(Scanner input, Computer pc) {
        int type;
        do {
            type = readInt(input, "Device type: 1. Keyboard  2. Printer");
        } while (type != 1 && type != 2);
        String name = readName(input, "Enter device name:");
        Connectable device;
        if (type == 1)
            device = new Keyboard(name);
        else
            device = new Printer(name);
        if (pc.connectDevice(device))
            System.out.println("Device connected.");
        else
            System.out.println("Invalid or duplicate device.");
    }

    private static boolean canUpgrade(Computer pc) {
        if (pc.isPoweredOn()) {
            System.out.println("Shut down the computer before replacing hardware.");
            return false;
        }
        return true;
    }

    private static int readInt(Scanner input, String prompt) {
        System.out.println(prompt);
        while (!input.hasNextInt()) {
            input.nextLine();
            System.out.println("Enter a whole number:");
        }
        int value = input.nextInt();
        input.nextLine();
        return value;
    }

    private static int readPositiveInt(Scanner input, String prompt) {
        int value;
        do {
            value = readInt(input, prompt);
            if (value <= 0)
                System.out.println("Enter a positive value.");
        } while (value <= 0);
        return value;
    }

    private static String readName(Scanner input, String prompt) {
        String name;
        do {
            System.out.println(prompt);
            name = input.nextLine().trim();
        } while (name.isEmpty());
        return name;
    }
}
