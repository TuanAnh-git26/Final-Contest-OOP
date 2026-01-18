import java.util.ArrayList;
import java.util.Scanner;

interface MobileManager {
    void addMobile();
    void editMobile();
    void sortedMobile();
    double getAllTotal();
}

public class Main {
    static ArrayList<Mobile> danhSachMobile = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========== MENU QUẢN LÝ MOBILE ==========");
            System.out.println("1. Thêm sản phẩm Mobile");
            System.out.println("2. Hiển thị danh sách Mobile");
            System.out.println("3. Cập nhật giá sản phẩm");
            System.out.println("4. Sắp xếp danh sách theo giá");
            System.out.println("5. Hiển thị tổng giá trị kho");
            System.out.println("6. Thoát");
            System.out.print(">> Mời chọn: ");
            String chon = sc.nextLine();

            switch (chon) {
                case "1":
                    themMobile();
                    break;
                case "2":
                    hienThiDanhSach();
                    break;
                case "3":
                    capNhatGia();
                    break;
                case "4":
                    sapXepTheoGia();
                    break;
                case "5":
                    hienThiTongGiaTri();
                    break;
                case "6":
                    System.out.println("Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
                    break;
            }
        }
    }

    static void themMobile() {
        Scanner sc = new Scanner(System.in);
        int i = 1;

        while (true) {
            System.out.println("\n=== Nhập thông tin sản phẩm thứ " + i + " ===");
            System.out.print("Nhập ID (* để thoát): ");
            String idStr = sc.nextLine();

            if (idStr.trim().equals("*"))
            {break;}

            try {
                int id = Integer.parseInt(idStr);

                System.out.print("Nhập tên sản phẩm: ");
                String name = sc.nextLine();

                System.out.print("Nhập kích thước màn hình (inch): ");
                double size = sc.nextDouble();
                sc.nextLine(); // Xóa Enter

                System.out.print("Nhập giá niêm yết: ");
                double price = sc.nextDouble();
                sc.nextLine(); // Xóa Enter

                System.out.print("Nhập số lượng: ");
                int quantity = sc.nextInt();
                sc.nextLine(); // Xóa Enter

                System.out.print("Nhập RAM (4G/8G): ");
                String ram = sc.nextLine();

                System.out.print("Nhập GPU: ");
                String gpu = sc.nextLine();

                System.out.print("Nhập số cổng kết nối: ");
                int port = sc.nextInt();
                sc.nextLine(); // Xóa Enter

                Mobile mobile = new Mobile(id, name, size, price, quantity, ram, gpu, port);
                danhSachMobile.add(mobile);

                System.out.println(">>> Đã thêm sản phẩm thành công!");
                i++;

            } catch (Exception e) {
                System.out.println("Lỗi: Vui lòng nhập đúng định dạng số!");
                sc.nextLine(); // Xóa dữ liệu lỗi
            }
        }
    }

    static void inTieuDe() {
        System.out.printf("%-10s| %-20s| %-10s| %-15s| %-10s| %-10s| %-20s| %-10s| %-20s\n",
                "ID", "Tên", "Size", "Giá", "SL", "RAM", "GPU", "Port", "Tổng giá");
//        System.out.println("-".repeat(130));
    }

    static void hienThiDanhSach() {
        if (danhSachMobile.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        System.out.println("\n=== DANH SÁCH SẢN PHẨM MOBILE ===");
        inTieuDe();
        for (Mobile mobile : danhSachMobile) {
            System.out.println(mobile);
        }
    }

    static void capNhatGia() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập ID sản phẩm cần cập nhật: ");

        try {
            int id = sc.nextInt();
            sc.nextLine(); // Xóa Enter
            boolean found = false;

            for (Mobile mobile : danhSachMobile) {
                if (mobile.getId() == id) {
                    System.out.println("Tìm thấy sản phẩm:");
                    inTieuDe();
                    System.out.println(mobile);
                    found = true;

                    System.out.print("Nhập giá mới: ");
                    double newPrice = sc.nextDouble();
                    sc.nextLine(); // Xóa Enter
                    mobile.setPrice(newPrice);

                    System.out.println(">>> Đã cập nhật giá thành công!");
                    break;
                }
            }

            if (!found) {
                System.out.println("Không tìm thấy sản phẩm có ID " + id);
            }

        } catch (Exception e) {
            System.out.println("Lỗi: Vui lòng nhập đúng định dạng số!");
        }
    }

    static void sapXepTheoGia() {
        if (danhSachMobile.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        danhSachMobile.sort((m1, m2) -> Double.compare(m1.getTotalPrice(), m2.getTotalPrice()));
        System.out.println(">>> Đã sắp xếp danh sách theo tổng giá!");
        hienThiDanhSach();
    }

    static void hienThiTongGiaTri() {
        double total = 0;
        for (Mobile mobile : danhSachMobile) {
            total += mobile.getTotalPrice();
        }

        System.out.println("\n=== TỔNG GIÁ TRỊ KHO ===");
        System.out.printf("Tổng giá trị tất cả Mobile: %.0f VNĐ\n", total);
    }
}