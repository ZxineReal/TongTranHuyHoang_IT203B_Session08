package bai2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        OldThermometer old = new OldThermometer();
        TemperatureSensor adapter = new ThermometerAdapter(old);

        SmartHomeFacade smartHome = new SmartHomeFacade(adapter);

        int choice;
        do {
            System.out.println("""
                    -------- SMART HOME --------
                    1. Xem nhiệt độ
                    2. Chế độ rời nhà
                    3. Chế độ ngủ
                    0. Thoát
                    """);
            System.out.print("Chọn: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> smartHome.getCurrentTemperature();
                case 2 -> smartHome.leaveHome();
                case 3 -> smartHome.sleepMode();
                case 0 -> System.out.println("Thoát...");
                default -> System.out.println("Chọn sai!");
            }

        } while (choice != 0);
    }
}