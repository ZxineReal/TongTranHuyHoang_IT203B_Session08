package bai1;

public class AirConditionerFactory extends DeviceFactory{
    @Override
    Device createDevice() {
        System.out.println("AirConditionerFactory: Đã thêm điều hòa mới");
        return new AirConditioner();
    }
}
