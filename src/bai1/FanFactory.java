package bai1;

public class FanFactory extends DeviceFactory{

    @Override
    Device createDevice() {
        System.out.println("FanFactory: Đã tạo quạt mới");
        return new Fan();
    }
}
