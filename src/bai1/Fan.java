package bai1;

public class Fan implements Device {

    @Override
    public void turnOn() {
        System.out.println("Đã bật quạt");
    }

    @Override
    public void turnOff() {
        System.out.println("Đã tắt quạt");
    }
}
