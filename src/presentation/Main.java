package presentation;

import business.OrderManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= HỆ THỐNG QUẢN LÝ SHOP =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Cập nhật khách hàng");
            System.out.println("3. Tạo đơn hàng mới");
            System.out.println("4. Xem danh sách đơn hàng");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Tên sản phẩm: "); String pName = sc.nextLine();
                        System.out.print("Giá: "); double price = Double.parseDouble(sc.nextLine());
                        manager.addProduct(pName, price);
                        break;
                    case 2:
                        System.out.print("ID khách hàng: "); int cId = Integer.parseInt(sc.nextLine());
                        System.out.print("Tên mới: "); String cName = sc.nextLine();
                        System.out.print("Email mới: "); String cEmail = sc.nextLine();
                        manager.updateCustomer(cId, cName, cEmail);
                        break;
                    case 3:
                        System.out.print("ID khách hàng: "); int cusId = Integer.parseInt(sc.nextLine());
                        System.out.print("ID sản phẩm: "); int proId = Integer.parseInt(sc.nextLine());
                        System.out.print("Số lượng: "); int qty = Integer.parseInt(sc.nextLine());
                        manager.createOrder(cusId, proId, qty);
                        break;
                    case 4:
                        manager.listAllOrders();
                        break;
                    case 0:
                        System.out.println("Kết thúc chương trình.");
                        return;
                }
            } catch (Exception e) {
                System.out.println(">>> Lỗi nhập liệu, vui lòng kiểm tra lại!");
            }
        }
    }
}
