package ppbouts.models;

import ppbouts.enums.OSDesktop;
import ppbouts.enums.Type;

public class Laptop extends Device implements Powerable, Updatable, RAMReplaceable, StorageReplaceable {
    public Laptop(Type type, String brand, String model, OSDesktop osDesktop, int ramSize, int storageSize) {
        super(type, brand, model, ramSize, storageSize, osDesktop);
    }

    @Override
    public void replaceStorage(int storageSize) {
        super.setStorageDesktop(storageSize);
        System.out.println("Storage berhasil diubah menjadi " + super.getStorageSize());
    }

    @Override
    public String getPrintDetail() {
        return getType() + ", " + getBrand() + ", " + getModel() + ", " + getOSDesktop() + ", " + getRamSize() + ", "
                + getStorageSize();
    }

    @Override
    public void turnOn() {
        System.out.println("Berhasil dinyalakan");
    }

    @Override
    public void turnOff() {
        System.out.println("Berhasil dimatikan");
    }

    @Override
    public void update() {
        System.out.println("Berhasil diupdate");
    }

    @Override
    public void replaceRAM(int ramSize) {
        super.setRAMDesktop(ramSize);
        System.out.println("RAM berhasil diganti menjadi " + super.getRamSize());
    }
}
