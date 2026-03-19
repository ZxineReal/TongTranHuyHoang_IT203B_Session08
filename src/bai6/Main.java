package bai6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SalesChannelFactory factory = null;

        System.out.println("Chọn kênh: 1.Website 2.Mobile 3.POS");
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> {
                factory = new WebsiteFactory();
                System.out.println("Bạn đã chọn kênh Website");
            }
            case 2 -> {
                factory = new MobileAppFactory();
                System.out.println("Bạn đã chọn kênh Mobile App");
            }
            case 3 -> {
                factory = new POSFactory();
                System.out.println("Bạn đã chọn kênh POS");
            }
        }

        System.out.print("Nhập giá sản phẩm: ");
        double price = sc.nextDouble();

        System.out.print("Nhập số lượng: ");
        int qty = sc.nextInt();

        OrderService order = new OrderService(factory);
        order.placeOrder("SP", price, qty);
    }
}