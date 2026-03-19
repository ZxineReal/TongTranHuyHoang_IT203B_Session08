package bai3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RemoteControl remote = new RemoteControl();

        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        int choice;

        do {
            System.out.println("""
                    -------- REMOTE --------
                    1. Gán nút
                    2. Nhấn nút
                    3. Undo
                    0. Thoát
                    """);
            System.out.print("Chọn: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Nhập số nút: ");
                    int btn = sc.nextInt();

                    System.out.println("""
                            1. Bật đèn
                            2. Tắt đèn
                            3. Bật quạt
                            4. Tắt quạt
                            5. Set điều hòa
                            """);
                    int cmd = sc.nextInt();

                    switch (cmd) {
                        case 1 -> remote.setCommand(btn, new LightOnCommand(light));
                        case 2 -> remote.setCommand(btn, new LightOffCommand(light));
                        case 3 -> remote.setCommand(btn, new FanOnCommand(fan));
                        case 4 -> remote.setCommand(btn, new FanOffCommand(fan));
                        case 5 -> {
                            System.out.print("Nhập nhiệt độ: ");
                            int t = sc.nextInt();
                            remote.setCommand(btn, new ACSetTemperatureCommand(ac, t));
                        }
                    }
                }

                case 2 -> {
                    System.out.print("Nhập nút: ");
                    int btn = sc.nextInt();
                    remote.pressButton(btn);
                }

                case 3 -> remote.undo();
            }

        } while (choice != 0);
    }
}
