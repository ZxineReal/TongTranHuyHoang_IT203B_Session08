package bai4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TemperatureSensor sensor = new TemperatureSensor();

        Fan fan = new Fan();
        Humidifier humidifier = new Humidifier();

        int choice;

        do {
            System.out.println("""
                    -------- SMART SENSOR --------
                    1. Đăng ký quạt
                    2. Đăng ký máy tạo ẩm
                    3. Set nhiệt độ
                    0. Thoát
                    """);
            System.out.print("Chọn: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    sensor.attach(fan);
                    System.out.println("Quạt: Đã đăng ký nhận thông báo");
                }
                case 2 -> {
                    sensor.attach(humidifier);
                    System.out.println("Máy tạo ẩm: Đã đăng ký");
                }
                case 3 -> {
                    System.out.print("Nhập nhiệt độ: ");
                    int temp = sc.nextInt();
                    sensor.setTemperature(temp);
                }
            }

        } while (choice != 0);
    }
}