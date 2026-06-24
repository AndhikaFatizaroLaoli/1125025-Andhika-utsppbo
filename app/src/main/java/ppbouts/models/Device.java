package ppbouts.models;

import ppbouts.enums.OSDesktop;
import ppbouts.enums.OSMobile;
import ppbouts.enums.Type;

public abstract class Device {
    private final Type type;
    private final String brand, model;
    private int ramSize, storageSize;
    private OSMobile operatingSystemMobile;
    private OSDesktop operatingSystemDesktop;

    public Device(Type type, String brand, String model, int ramSize, int storageSize, OSMobile operatingSystemMobile) {
        this.type = type;
        this.brand = brand;
        this.model = model;
        this.ramSize = ramSize;
        this.storageSize = storageSize;
        this.operatingSystemMobile = operatingSystemMobile;
    }

    public Device(Type type, String brand, String model, int ramSize, int storageSize,
            OSDesktop operatingSystemDesktop) {
        this.type = type;
        this.brand = brand;
        this.model = model;
        this.ramSize = ramSize;
        this.storageSize = storageSize;
        this.operatingSystemDesktop = operatingSystemDesktop;
    }

    public abstract String getPrintDetail();

    public Type getType() {
        return this.type;
    }

    public String getBrand() {
        return this.brand;
    }

    public String getModel() {
        return this.model;
    }

    public int getRamSize() {
        return this.ramSize;
    }

    public int getStorageSize() {
        return this.storageSize;
    }

    public OSMobile getOSMobile() {
        return this.operatingSystemMobile;
    }

    public OSDesktop getOSDesktop() {
        return this.operatingSystemDesktop;
    }

    public void setRAMDesktop(int ramSize) {
        this.ramSize = ramSize;
    }

    public void setStorageDesktop(int storageSize) {
        this.storageSize = storageSize;
    }
}
