package ppbouts.controllers;

import java.util.ArrayList;

import ppbouts.models.Device;

public class DeviceController {

    private final ArrayList<Device> daftarDevice = new ArrayList<>();

    public void tambahDevice(Device device) {
        daftarDevice.add(device);
    }

    public void printSemuaDevice() {
        for (Device d : daftarDevice) {
            System.out.println(d.getPrintDetail());
        }
    }
}
