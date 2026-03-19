package bai1;

public class LightFactory extends DeviceFactory{
    @Override
    Device createDevice() {
        System.out.println("LightFactory: Đã thêm đèn mới");
        return new Light();
    }
}
