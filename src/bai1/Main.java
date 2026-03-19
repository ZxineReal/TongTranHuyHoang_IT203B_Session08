package bai1;

import java.util.Scanner;

public class Main {
    static void main() {
        HardwareConnection connection = null;
        Device device = null;
        Scanner sc = new Scanner(System.in);

        int choice = 0;

        do {
            System.out.println("""
                    1. Kết nối phần cứng
                    2. Tạo thiết bị mới
                    3. Bật / tắt thiết bị vừa tạo
                    4. Thoát
                    Lựa chọn của bạn:
                    """);

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    connection = HardwareConnection.getInstance();
                    break;
                case 2:
                    DeviceFactory factory = null;
                    System.out.println("Chọn loại: 1. Đèn, 2. Quạt, 3. Điều hòa");
                    int type = sc.nextInt();

                    switch (type) {
                        case 1:
                            factory = new LightFactory();
                            break;
                        case 2:
                            factory = new FanFactory();
                            break;
                        case 3:
                            factory = new AirConditionerFactory();
                            break;
                        default:
                            System.out.println("Lựa chọn không hợp lệ!");
                            continue;
                    }
                    break;
                case 3:
                    if (device != null) {
                        device.turnOn();
                    } else {
                        System.out.println("Chưa có thiết bị!");
                    }
                    break;
                case 4:
                    System.out.println("Kết thúc chương trình");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
                    break;
            }
        } while (choice != 4);
    }
}
