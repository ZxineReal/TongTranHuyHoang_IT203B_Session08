package bai1;

public class Light implements Device{
    @Override
    public void turnOn() {
        System.out.println("Đã bật đèn");
    }

    @Override
    public void turnOff() {
        System.out.println("Đã tắt đèn");
    }
}
