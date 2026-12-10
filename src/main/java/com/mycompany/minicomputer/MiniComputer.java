package com.mycompany.minicomputer;

import java.util.Scanner;

public class MiniComputer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int setup;
        do {
            System.out.println("1. Use default computer");
            System.out.println("2. Create custom computer");
            setup = input.nextInt();
        } while (setup != 1 && setup != 2);

        CPU cpu1;
        Ram ram1;
        Storage storage1;
        String name;

        if (setup == 1) {
            name = "My Computer";
            cpu1 = new CPU("Intel Core i7", 8, 3.5);
            ram1 = new Ram(16);
            storage1 = new SSD("SSD", 512);
        } else {
            input.nextLine();
            System.out.println("Enter computer name:");
            name = input.nextLine();
            System.out.println("Enter CPU model:");
            String model = input.nextLine();
            System.out.println("Enter number of cores:");
            int cores = input.nextInt();
            while (cores <= 0) {
                System.out.println("Enter a positive number of cores:");
                cores = input.nextInt();
            }
            System.out.println("Enter clock speed in GHz:");
            double speed = input.nextDouble();
            while (speed <= 0) {
                System.out.println("Enter a positive speed:");
                speed = input.nextDouble();
            }
            System.out.println("Enter RAM capacity in GB:");
            int ramSize = input.nextInt();
            while (ramSize <= 0) {
                System.out.println("Enter a positive RAM capacity:");
                ramSize = input.nextInt();
            }
            input.nextLine();
            System.out.println("Enter storage name:");
            String storageName = input.nextLine();
            System.out.println("Enter storage capacity in GB:");
            int storageSize = input.nextInt();
            while (storageSize <= 0) {
                System.out.println("Enter a positive storage capacity:");
                storageSize = input.nextInt();
            }
            cpu1 = new CPU(model, cores, speed);
            ram1 = new Ram(ramSize);
            storage1 = storageName.equalsIgnoreCase("HDD")
                    ? new HDD(storageName, storageSize) : new SSD(storageName, storageSize);
        }

        Computer pc = new Computer(name, cpu1, ram1, storage1);
        int choice;
        int amount;
        do {
            System.out.println("===== Main Menu =====");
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
            choice = input.nextInt();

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
                    ram1.displaySpecifications();
                    break;
                case 5:
                    System.out.println("Enter memory to allocate in GB:");
                    amount = input.nextInt();
                    if (ram1.allocateMemory(amount))
                        System.out.println("Memory allocated.");
                    else
                        System.out.println("Invalid amount or not enough memory.");
                    break;
                case 6:
                    System.out.println("Enter memory to release in GB:");
                    amount = input.nextInt();
                    if (ram1.releaseMemory(amount))
                        System.out.println("Memory released.");
                    else
                        System.out.println("Invalid amount to release.");
                    break;
                case 7:
                    storage1.displaySpecifications();
                    break;
                case 8:
                    System.out.println("Enter data size in GB:");
                    amount = input.nextInt();
                    if (storage1.storeData(amount))
                        System.out.println("Data stored.");
                    else
                        System.out.println("Invalid amount or not enough storage.");
                    break;
                case 9:
                    System.out.println("Enter data size to remove in GB:");
                    amount = input.nextInt();
                    if (storage1.removeData(amount))
                        System.out.println("Data removed.");
                    else
                        System.out.println("Invalid amount to remove.");
                    break;
                case 10:
                    pc.displayPowerStatus();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        input.close();
    }
}
