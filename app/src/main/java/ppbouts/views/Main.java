package ppbouts.views;

import java.util.Scanner;

import ppbouts.controllers.DeviceController;
import ppbouts.enums.OSDesktop;
import ppbouts.enums.OSMobile;
import ppbouts.enums.Type;
import ppbouts.models.Handphone;
import ppbouts.models.Komputer;
import ppbouts.models.Laptop;
import ppbouts.utils.ScannerUtil;

public class Main {
    private static Scanner scanner;
    private static DeviceController deviceCtrl;

    public Main() {
        scanner = new Scanner(System.in);
        deviceCtrl = new DeviceController();
    }

    public void run() {
        while (true) {
            int menu = Integer
                    .parseInt(ScannerUtil.inputString("Menu \n 1. Tambah Device \n 2. Tampilkan Device \n 3. Exit",
                            scanner));

            switch (menu) {
                case 1:
                    menu1();
                    break;
                case 2:
                    menu2();
                    break;
                case 3:
                    System.exit(0);
                default:
                    break;
            }
        }
    }

    private static void menu1() {
        OSMobile osMobile;
        OSDesktop osDesktop;

        int type = Integer.parseInt(ScannerUtil.inputString("Menu \n 1. Handphone \n 2. Laptop \n 3. Komputer",
                scanner));
        switch (type) {
            case 1 -> {
                String brand = ScannerUtil.inputString("Nama Brand", scanner);
                String model = ScannerUtil.inputString("Nama Model", scanner);
                int os = Integer.parseInt(ScannerUtil.inputString("Operating System \n 1. Andoid \n 2. IOS", scanner));
                osMobile = switch (os) {
                    case 1 -> OSMobile.ANDROID;
                    case 2 -> OSMobile.IOS;
                    default -> OSMobile.ANDROID;
                };
                int ramSize = Integer.parseInt(ScannerUtil.inputString("Size RAM", scanner));
                int storageSize = Integer.parseInt(ScannerUtil.inputString("Size Storage", scanner));
                deviceCtrl.tambahDevice(new Handphone(Type.HANDPHONE, brand, model, osMobile, ramSize, storageSize));
            }
            case 2 -> {
                String brand = ScannerUtil.inputString("Nama Brand", scanner);
                String model = ScannerUtil.inputString("Nama Model", scanner);
                int os = Integer.parseInt(
                        ScannerUtil.inputString("Operating System \n 1. Windows \n 2. Linux \n 3. Mac", scanner));
                osDesktop = switch (os) {
                    case 1 -> OSDesktop.WINDOWS;
                    case 2 -> OSDesktop.LINUX;
                    case 3 -> OSDesktop.MAC;
                    default -> OSDesktop.WINDOWS;
                };
                int ramSize = Integer.parseInt(ScannerUtil.inputString("Size RAM", scanner));
                int storageSize = Integer.parseInt(ScannerUtil.inputString("Size Storage", scanner));
                deviceCtrl.tambahDevice(new Laptop(Type.LAPTOP, brand, model, osDesktop, ramSize, storageSize));
            }
            case 3 -> {
                String brand = ScannerUtil.inputString("Nama Brand", scanner);
                String model = ScannerUtil.inputString("Nama Model", scanner);
                int os = Integer.parseInt(
                        ScannerUtil.inputString("Operating System \n 1. Windows \n 2. Linux \n 3. Mac", scanner));
                osDesktop = switch (os) {
                    case 1 -> OSDesktop.WINDOWS;
                    case 2 -> OSDesktop.LINUX;
                    case 3 -> OSDesktop.MAC;
                    default -> OSDesktop.WINDOWS;
                };
                int ramSize = Integer.parseInt(ScannerUtil.inputString("Size RAM", scanner));
                int storageSize = Integer.parseInt(ScannerUtil.inputString("Size Storage", scanner));
                String cpu = ScannerUtil.inputString("CPU", scanner);
                String gpu = ScannerUtil.inputString("GPU", scanner);
                deviceCtrl.tambahDevice(
                        new Komputer(Type.KOMPUTER, brand, model, osDesktop, ramSize, storageSize, cpu, gpu));
            }
            default -> System.out.println("Input tidak valid");
        }
    }

    private static void menu2() {
        deviceCtrl.printSemuaDevice();
    }
}
