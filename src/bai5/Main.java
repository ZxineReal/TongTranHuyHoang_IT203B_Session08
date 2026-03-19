package bai5;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        TemperatureSensor sensor = new TemperatureSensor();
        sensor.attach(fan);
        sensor.attach(ac);

        Command sleepMode = new SleepModeCommand(List.of(
                new LightOffCommand(light),
                new ACSetCommand(ac, 28),
                new FanLowCommand(fan)
        ));

        int choice;
        do {
            System.out.println("""
                    -------- SMART SLEEP MODE --------
                    1. Kích hoạt chế độ ngủ
                    2. Thay đổi nhiệt độ
                    0. Thoát
                    """);
            System.out.print("Chọn: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> sleepMode.execute();

                case 2 -> {
                    System.out.print("Nhập nhiệt độ: ");
                    int temp = sc.nextInt();
                    sensor.setTemperature(temp);
                }
            }

        } while (choice != 0);
    }
}
