package com.mycompany.minicomputer;

import java.util.Scanner;

public class MiniComputer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int setup;
        do {
            System.out.println("1. Use default computer");
            System.out.println("2. Create custom computer");
            System.out.println("Choose:");
            while (!input.hasNextInt()) {
                input.nextLine();
                System.out.println("Enter a whole number:");
            }
            setup = input.nextInt();
            input.nextLine();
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
            System.out.println("Enter computer name:");
            String computerName = input.nextLine();
            while (computerName.trim().equals("")) {
                System.out.println("Enter computer name:");
                computerName = input.nextLine();
            }
            name = computerName;
            System.out.println("Enter CPU model:");
            String model = input.nextLine();
            while (model.trim().equals("")) {
                System.out.println("Enter CPU model:");
                model = input.nextLine();
            }
            System.out.println("Enter number of cores:");
            while (!input.hasNextInt()) {
                input.nextLine();
                System.out.println("Enter a whole number:");
            }
            int cores = input.nextInt();
            input.nextLine();
            while (cores <= 0) {
                System.out.println("Enter a positive value:");
                while (!input.hasNextInt()) {
                    input.nextLine();
                    System.out.println("Enter a whole number:");
                }
                cores = input.nextInt();
                input.nextLine();
            }
            System.out.println("Enter clock speed in GHz:");
            while (!input.hasNextDouble()) {
                input.nextLine();
                System.out.println("Enter a number:");
            }
            double speed = input.nextDouble();
            input.nextLine();
            while (!(speed > 0 && speed <= Double.MAX_VALUE)) {
                System.out.println("Enter a positive speed:");
                while (!input.hasNextDouble()) {
                    input.nextLine();
                    System.out.println("Enter a number:");
                }
                speed = input.nextDouble();
                input.nextLine();
            }
            cpu1 = new CPU(model, cores, speed);
            System.out.println("Enter RAM capacity in GB:");
            while (!input.hasNextInt()) {
                input.nextLine();
                System.out.println("Enter a whole number:");
            }
            int ramSize = input.nextInt();
            input.nextLine();
            while (ramSize <= 0) {
                System.out.println("Enter a positive value:");
                while (!input.hasNextInt()) {
                    input.nextLine();
                    System.out.println("Enter a whole number:");
                }
                ramSize = input.nextInt();
                input.nextLine();
            }
            ram1 = new Ram(ramSize);
            System.out.println("Storage type: 1. HDD  2. SSD");
            while (!input.hasNextInt()) {
                input.nextLine();
                System.out.println("Enter a whole number:");
            }
            int type = input.nextInt();
            input.nextLine();
            while (type != 1 && type != 2) {
                System.out.println("Storage type: 1. HDD  2. SSD");
                while (!input.hasNextInt()) {
                    input.nextLine();
                    System.out.println("Enter a whole number:");
                }
                type = input.nextInt();
                input.nextLine();
            }
            System.out.println("Enter storage name:");
            String storageName = input.nextLine();
            while (storageName.trim().equals("")) {
                System.out.println("Enter storage name:");
                storageName = input.nextLine();
            }
            System.out.println("Enter storage capacity in GB:");
            while (!input.hasNextInt()) {
                input.nextLine();
                System.out.println("Enter a whole number:");
            }
            int storageSize = input.nextInt();
            input.nextLine();
            while (storageSize <= 0) {
                System.out.println("Enter a positive value:");
                while (!input.hasNextInt()) {
                    input.nextLine();
                    System.out.println("Enter a whole number:");
                }
                storageSize = input.nextInt();
                input.nextLine();
            }
            if (type == 1)
                storage1 = new HDD(storageName, storageSize);
            else
                storage1 = new SSD(storageName, storageSize);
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
            System.out.println("Choose:");
            while (!input.hasNextInt()) {
                input.nextLine();
                System.out.println("Enter a whole number:");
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
                    System.out.println("Enter memory to allocate in GB:");
                    while (!input.hasNextInt()) {
                        input.nextLine();
                        System.out.println("Enter a whole number:");
                    }
                    amount = input.nextInt();
                    input.nextLine();
                    if (pc.getRam().allocateMemory(amount))
                        System.out.println("Memory allocated.");
                    else
                        System.out.println("Invalid amount or not enough memory.");
                    break;
                case 6:
                    System.out.println("Enter memory to release in GB:");
                    while (!input.hasNextInt()) {
                        input.nextLine();
                        System.out.println("Enter a whole number:");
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
                    System.out.println("Enter data size to write in GB:");
                    while (!input.hasNextInt()) {
                        input.nextLine();
                        System.out.println("Enter a whole number:");
                    }
                    amount = input.nextInt();
                    input.nextLine();
                    if (pc.getStorage().writeData(amount))
                        System.out.println("Data stored.");
                    else
                        System.out.println("Invalid amount or not enough storage.");
                    break;
                case 9:
                    System.out.println("Enter data size to remove in GB:");
                    while (!input.hasNextInt()) {
                        input.nextLine();
                        System.out.println("Enter a whole number:");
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
                case 11:
                    System.out.println("Enter data size to read in GB:");
                    while (!input.hasNextInt()) {
                        input.nextLine();
                        System.out.println("Enter a whole number:");
                    }
                    amount = input.nextInt();
                    input.nextLine();
                    if (pc.getStorage().readData(amount))
                        System.out.println("Data read.");
                    else
                        System.out.println("Invalid amount or not enough stored data.");
                    break;
                case 12:
                    if (pc.isPoweredOn()) {
                        System.out.println("Shut down the computer first.");
                    } else {
                        System.out.println("Enter CPU model:");
                        String model = input.nextLine();
                        while (model.trim().equals("")) {
                            System.out.println("Enter CPU model:");
                            model = input.nextLine();
                        }
                        System.out.println("Enter number of cores:");
                        while (!input.hasNextInt()) {
                            input.nextLine();
                            System.out.println("Enter a whole number:");
                        }
                        int cores = input.nextInt();
                        input.nextLine();
                        while (cores <= 0) {
                            System.out.println("Enter a positive value:");
                            while (!input.hasNextInt()) {
                                input.nextLine();
                                System.out.println("Enter a whole number:");
                            }
                            cores = input.nextInt();
                            input.nextLine();
                        }
                        System.out.println("Enter clock speed in GHz:");
                        while (!input.hasNextDouble()) {
                            input.nextLine();
                            System.out.println("Enter a number:");
                        }
                        double speed = input.nextDouble();
                        input.nextLine();
                        while (!(speed > 0 && speed <= Double.MAX_VALUE)) {
                            System.out.println("Enter a positive speed:");
                            while (!input.hasNextDouble()) {
                                input.nextLine();
                                System.out.println("Enter a number:");
                            }
                            speed = input.nextDouble();
                            input.nextLine();
                        }
                        CPU newCPU = new CPU(model, cores, speed);
                        if (pc.replaceCPU(newCPU))
                            System.out.println("CPU replaced.");
                        else
                            System.out.println("Replacement failed.");
                    }
                    break;
                case 13:
                    if (pc.isPoweredOn()) {
                        System.out.println("Shut down the computer first.");
                    } else {
                        System.out.println("Enter new RAM capacity in GB:");
                        while (!input.hasNextInt()) {
                            input.nextLine();
                            System.out.println("Enter a whole number:");
                        }
                        int size = input.nextInt();
                        input.nextLine();
                        while (size <= 0) {
                            System.out.println("Enter a positive value:");
                            while (!input.hasNextInt()) {
                                input.nextLine();
                                System.out.println("Enter a whole number:");
                            }
                            size = input.nextInt();
                            input.nextLine();
                        }
                        Ram newRam = new Ram(size);
                        if (pc.replaceRam(newRam))
                            System.out.println("RAM replaced.");
                        else
                            System.out.println("Replacement failed.");
                    }
                    break;
                case 14:
                    if (pc.isPoweredOn()) {
                        System.out.println("Shut down the computer first.");
                    } else {
                        System.out.println("Storage type: 1. HDD  2. SSD");
                        while (!input.hasNextInt()) {
                            input.nextLine();
                            System.out.println("Enter a whole number:");
                        }
                        int type = input.nextInt();
                        input.nextLine();
                        while (type != 1 && type != 2) {
                            System.out.println("Storage type: 1. HDD  2. SSD");
                            while (!input.hasNextInt()) {
                                input.nextLine();
                                System.out.println("Enter a whole number:");
                            }
                            type = input.nextInt();
                            input.nextLine();
                        }
                        System.out.println("Enter storage name:");
                        String storageName = input.nextLine();
                        while (storageName.trim().equals("")) {
                            System.out.println("Enter storage name:");
                            storageName = input.nextLine();
                        }
                        System.out.println("Enter storage capacity in GB:");
                        while (!input.hasNextInt()) {
                            input.nextLine();
                            System.out.println("Enter a whole number:");
                        }
                        int storageSize = input.nextInt();
                        input.nextLine();
                        while (storageSize <= 0) {
                            System.out.println("Enter a positive value:");
                            while (!input.hasNextInt()) {
                                input.nextLine();
                                System.out.println("Enter a whole number:");
                            }
                            storageSize = input.nextInt();
                            input.nextLine();
                        }
                        Storage newStorage;
                        if (type == 1)
                            newStorage = new HDD(storageName, storageSize);
                        else
                            newStorage = new SSD(storageName, storageSize);
                        if (pc.replaceStorage(newStorage))
                            System.out.println("Storage replaced. Old data is not transferred.");
                        else
                            System.out.println("Replacement failed.");
                    }
                    break;
                case 15: {
                    System.out.println("Device type: 1. Keyboard  2. Printer");
                    while (!input.hasNextInt()) {
                        input.nextLine();
                        System.out.println("Enter a whole number:");
                    }
                    int type = input.nextInt();
                    input.nextLine();
                    while (type != 1 && type != 2) {
                        System.out.println("Device type: 1. Keyboard  2. Printer");
                        while (!input.hasNextInt()) {
                            input.nextLine();
                            System.out.println("Enter a whole number:");
                        }
                        type = input.nextInt();
                        input.nextLine();
                    }
                    System.out.println("Enter device name:");
                    String deviceName = input.nextLine();
                    while (deviceName.trim().equals("")) {
                        System.out.println("Enter device name:");
                        deviceName = input.nextLine();
                    }
                    Connectable device;
                    if (type == 1)
                        device = new Keyboard(deviceName);
                    else
                        device = new Printer(deviceName);
                    if (pc.connectDevice(device))
                        System.out.println("Device connected.");
                    else
                        System.out.println("Invalid or duplicate device.");
                    break;
                }
                case 16: {
                    System.out.println("Enter connected device name:");
                    String deviceName = input.nextLine();
                    while (deviceName.trim().equals("")) {
                        System.out.println("Enter connected device name:");
                        deviceName = input.nextLine();
                    }
                    if (pc.disconnectDevice(deviceName))
                        System.out.println("Device disconnected.");
                    else
                        System.out.println("Device not found.");
                    break;
                }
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
}
