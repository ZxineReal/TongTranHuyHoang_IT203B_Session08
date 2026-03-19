package bai1;

public class AirConditioner implements Device{
    @Override
    public void turnOn() {
        System.out.println("Đã bật điều hòa");
    }

    @Override
    public void turnOff() {
        System.out.println("Đã tắt điều hòa");
    }
}
