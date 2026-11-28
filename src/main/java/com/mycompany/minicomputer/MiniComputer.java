package com.mycompany.minicomputer;

import java.util.Scanner;

public class MiniComputer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("===== MiniComputer Phase 1 =====");
        System.out.println("1. Use default computer");
        System.out.println("2. Create custom computer");
        int setup = readInt(input);
        while (setup != 1 && setup != 2) {
            System.out.println("Enter 1 or 2:");
            setup = readInt(input);
        }

        CPU cpu1;
        Ram ram1;
        Storage storage1;
        String name;
        if (setup == 2) {
            System.out.print("Computer name: ");
            name = input.nextLine();
            System.out.print("CPU model: ");
            String model = input.nextLine();
            System.out.print("Number of cores: ");
            int cores = readInt(input);
            while (cores <= 0) {
                System.out.println("Enter a positive number of cores:");
                cores = readInt(input);
            }
            System.out.print("Clock speed in GHz: ");
            double speed = readDouble(input);
            while (!(speed > 0 && speed <= Double.MAX_VALUE)) {
                System.out.println("Enter a positive clock speed:");
                speed = readDouble(input);
            }
            System.out.print("RAM capacity in GB: ");
            int ramSize = readInt(input);
            while (ramSize <= 0) {
                System.out.println("Enter a positive RAM capacity:");
                ramSize = readInt(input);
            }
            System.out.print("Storage name: ");
            String storageName = input.nextLine();
            System.out.print("Storage capacity in GB: ");
            int storageSize = readInt(input);
            while (storageSize <= 0) {
                System.out.println("Enter a positive storage capacity:");
                storageSize = readInt(input);
            }
            cpu1 = new CPU(model, cores, speed);
            ram1 = new Ram(ramSize);
            storage1 = new Storage(storageName, storageSize);
        } else {
            name = "My Computer";
            cpu1 = new CPU("Intel Core i7", 8, 3.5);
            ram1 = new Ram(16);
            storage1 = new Storage("SSD", 512);
        }

        Computer pc = new Computer(name, cpu1, ram1, storage1);
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n===== Main Menu =====");
            System.out.println("1. Power on");
            System.out.println("2. Shut down");
            System.out.println("3. Display computer specifications");
            System.out.println("4. Display RAM");
            System.out.println("5. Allocate RAM");
            System.out.println("6. Release RAM");
            System.out.println("7. Display storage");
            System.out.println("8. Store data");
            System.out.println("9. Remove data");
            System.out.println("10. Display power status");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = readInt(input);

            if (choice == 1) {
                pc.powerOn();
                pc.displayPowerStatus();
            } else if (choice == 2) {
                pc.shutDown();
                pc.displayPowerStatus();
            } else if (choice == 3) {
                pc.displaySpecifications();
            } else if (choice == 4) {
                pc.getRam().displaySpecifications();
            } else if (choice == 5) {
                System.out.print("Memory to allocate in GB: ");
                int amount = readInt(input);
                if (pc.getRam().allocateMemory(amount))
                    System.out.println("Memory allocated.");
                else
                    System.out.println("Invalid amount or not enough memory.");
            } else if (choice == 6) {
                System.out.print("Memory to release in GB: ");
                int amount = readInt(input);
                if (pc.getRam().releaseMemory(amount))
                    System.out.println("Memory released.");
                else
                    System.out.println("Invalid amount to release.");
            } else if (choice == 7) {
                pc.getStorage().displaySpecifications();
            } else if (choice == 8) {
                System.out.print("Data size in GB: ");
                int amount = readInt(input);
                if (pc.getStorage().storeData(amount))
                    System.out.println("Data stored.");
                else
                    System.out.println("Invalid amount or not enough storage.");
            } else if (choice == 9) {
                System.out.print("Data size to remove in GB: ");
                int amount = readInt(input);
                if (pc.getStorage().removeData(amount))
                    System.out.println("Data removed.");
                else
                    System.out.println("Invalid amount to remove.");
            } else if (choice == 10) {
                pc.displayPowerStatus();
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        }
        input.close();
    }

    private static int readInt(Scanner input) {
        while (!input.hasNextInt()) {
            System.out.println("Enter an integer number:");
            input.nextLine();
        }
        int number = input.nextInt();
        input.nextLine();
        return number;
    }

    private static double readDouble(Scanner input) {
        while (!input.hasNextDouble()) {
            System.out.println("Enter a number:");
            input.nextLine();
        }
        double number = input.nextDouble();
        input.nextLine();
        return number;
    }
}
