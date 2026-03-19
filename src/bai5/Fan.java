package bai5;

public class Fan implements Observer {
    private String speed = "Tắt";

    public void setLow() {
        speed = "Thấp";
        System.out.println("Quạt: Chạy tốc độ thấp");
    }

    @Override
    public void update(int temp) {
        if (temp > 30) {
            speed = "Mạnh";
            System.out.println("Quạt: Nhiệt độ cao, chạy tốc độ mạnh");
        }
    }
}
