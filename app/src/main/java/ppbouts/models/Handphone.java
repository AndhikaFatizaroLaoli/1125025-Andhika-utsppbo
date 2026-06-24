package ppbouts.models;

import ppbouts.enums.OSMobile;
import ppbouts.enums.Type;

public class Handphone extends Device implements Powerable, Updatable, Callable {
    public Handphone(Type type, String brand, String model, OSMobile osMobile, int ramSize, int storageSize) {
        super(type, brand, model, ramSize, storageSize, osMobile);
    }

    @Override
    public String getPrintDetail() {
        return getType() + ", " + getBrand() + ", " + getModel() + ", " + getOSMobile() + ", " + getRamSize() + ", "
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
    public void makeCall() {
        System.out.println("Berhasil terhubung");
    }

}
