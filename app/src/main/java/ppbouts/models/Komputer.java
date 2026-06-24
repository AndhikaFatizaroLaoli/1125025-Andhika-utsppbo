package ppbouts.models;

import ppbouts.enums.OSDesktop;
import ppbouts.enums.Type;

public class Komputer extends Device
        implements Powerable, Updatable, RAMReplaceable, StorageReplaceable, CPUReplaceable, GPUReplacable {
    private String gpu, cpu;

    public Komputer(Type type, String brand, String model, OSDesktop osDesktop, int ramSize, int storageSize,
            String cpu,
            String gpu) {
        super(type, brand, model, ramSize, storageSize, osDesktop);
        this.gpu = gpu;
        this.cpu = cpu;
    }

    public String getGPU() {
        return this.gpu;
    }

    public String getCPU() {
        return this.cpu;
    }

    @Override
    public String getPrintDetail() {
        return getType() + ", " + getBrand() + ", " + getModel() + ", " + getOSDesktop() + ", " + getRamSize() + ", "
                + getStorageSize()
                + ", " + this.cpu + ", " + this.gpu;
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

    @Override
    public void replaceStorage(int storageSize) {
        super.setStorageDesktop(storageSize);
        System.out.println("Storage berhasil diubah menjadi " + super.getStorageSize());
    }

    @Override
    public void replaceCPU(String cpu) {
        this.cpu = cpu;
        System.out.println("CPU berhasil diganti menjadi " + this.cpu);
    }

    @Override
    public void replaceGPU(String gpu) {
        this.gpu = gpu;
        System.out.println("GPU berhasil diganti menjadi " + this.gpu);
    }
}
