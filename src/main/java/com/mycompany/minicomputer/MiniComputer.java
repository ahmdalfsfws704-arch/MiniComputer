package com.mycompany.minicomputer;

import java.util.Scanner;

public class MiniComputer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== MiniComputer Phase 1 =====");
        int setup;
        do {
            System.out.println("1. Use default computer");
            System.out.println("2. Create custom computer");
            while (!input.hasNextInt()) {
                System.out.println("Enter an integer number:");
                input.nextLine();
            }
            setup = input.nextInt();
            input.nextLine();
        } while (setup != 1 && setup != 2);

        CPU cpu1;
        Ram ram1;
        Storage storage1;
        String name;

        if (setup == 2) {
            System.out.print("Computer name: ");
            name = input.nextLine();

            System.out.print("CPU model: ");
            String model = input.nextLine();

            int cores;
            do {
                System.out.print("Number of cores: ");
                while (!input.hasNextInt()) {
                    System.out.println("Enter an integer number:");
                    input.nextLine();
                }
                cores = input.nextInt();
                input.nextLine();
            } while (cores <= 0);

            double speed;
            do {
                System.out.print("Clock speed in GHz: ");
                while (!input.hasNextDouble()) {
                    System.out.println("Enter a number:");
                    input.nextLine();
                }
                speed = input.nextDouble();
                input.nextLine();
            } while (!(speed > 0 && speed <= Double.MAX_VALUE));

            int ramSize;
            do {
                System.out.print("RAM capacity in GB: ");
                while (!input.hasNextInt()) {
                    System.out.println("Enter an integer number:");
                    input.nextLine();
                }
                ramSize = input.nextInt();
                input.nextLine();
            } while (ramSize <= 0);

            System.out.print("Storage name: ");
            String storageName = input.nextLine();

            int storageSize;
            do {
                System.out.print("Storage capacity in GB: ");
                while (!input.hasNextInt()) {
                    System.out.println("Enter an integer number:");
                    input.nextLine();
                }
                storageSize = input.nextInt();
                input.nextLine();
            } while (storageSize <= 0);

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

        int choice;
        int amount;
        do {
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

            while (!input.hasNextInt()) {
                System.out.println("Enter an integer number:");
                input.nextLine();
            }
            choice = input.nextInt();
            input.nextLine();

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
                    System.out.print("Memory to allocate in GB: ");
                    while (!input.hasNextInt()) {
                        System.out.println("Enter an integer number:");
                        input.nextLine();
                    }
                    amount = input.nextInt();
                    input.nextLine();
                    if (pc.getRam().allocateMemory(amount))
                        System.out.println("Memory allocated.");
                    else
                        System.out.println("Invalid amount or not enough memory.");
                    break;

                case 6:
                    System.out.print("Memory to release in GB: ");
                    while (!input.hasNextInt()) {
                        System.out.println("Enter an integer number:");
                        input.nextLine();
                    }
                    amount = input.nextInt();
                    input.nextLine();
                    if (pc.getRam().releaseMemory(amount))
                        System.out.println("Memory released.");
                    else
                        System.out.println("Invalid amount to release.");
                    break;

                case 7:
                    pc.getStorage().displaySpecifications();
                    break;

                case 8:
                    System.out.print("Data size in GB: ");
                    while (!input.hasNextInt()) {
                        System.out.println("Enter an integer number:");
                        input.nextLine();
                    }
                    amount = input.nextInt();
                    input.nextLine();
                    if (pc.getStorage().storeData(amount))
                        System.out.println("Data stored.");
                    else
                        System.out.println("Invalid amount or not enough storage.");
                    break;

                case 9:
                    System.out.print("Data size to remove in GB: ");
                    while (!input.hasNextInt()) {
                        System.out.println("Enter an integer number:");
                        input.nextLine();
                    }
                    amount = input.nextInt();
                    input.nextLine();
                    if (pc.getStorage().removeData(amount))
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
