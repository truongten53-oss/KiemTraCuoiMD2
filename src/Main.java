import exception.NotFoundBankAccountException;
import service.BankAccountService;
import utils.ValidationUtils;

import java.util.Scanner;

public class Main {
    private static BankAccountService service = new BankAccountService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n-- CHƯƠNG TRÌNH QUẢN LÝ TÀI KHOẢN NGÂN HÀNG --");
            System.out.println("1. Thêm mới");
            System.out.println("2. Xóa");
            System.out.println("3. Xem danh sách các tài khoản ngân hàng");
            System.out.println("4. Tìm kiếm");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addNewAccount();
                    break;
                case "2":
                    deleteAccount();
                    break;
                case "3":
                    service.displayAllAccounts();
                    break;
                case "4":
                    searchAccount();
                    break;
                case "5":
                    System.out.println("Đã thoát chương trình.");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }
        }
    }

    private static void addNewAccount() {
        System.out.println("Chọn loại tài khoản: 1. Tiết kiệm | 2. Thanh toán");
        String type = scanner.nextLine();

        System.out.print("Nhập mã tài khoản: ");
        String code = scanner.nextLine();
        System.out.print("Nhập tên chủ tài khoản: ");
        String name = scanner.nextLine();
        System.out.print("Nhập ngày tạo: ");
        String date = scanner.nextLine();

        if (!ValidationUtils.isNotEmpty(code) || !ValidationUtils.isNotEmpty(name)) {
            System.out.println("Lỗi: Mã tài khoản và Tên không được để trống!");
            return;
        }

        if (type.equals("1")) {
            System.out.print("Nhập số tiền gửi tiết kiệm: ");
            double amount = Double.parseDouble(scanner.nextLine());
            System.out.print("Nhập ngày gửi: ");
            String savingDate = scanner.nextLine();
            System.out.print("Nhập lãi suất: ");
            double rate = Double.parseDouble(scanner.nextLine());
            System.out.print("Nhập kỳ hạn (tháng): ");
            int term = Integer.parseInt(scanner.nextLine());

            if (!ValidationUtils.isPositiveNumber(amount)) {
                System.out.println("Lỗi: Số tiền gửi phải là số dương!");
                return;
            }
            service.addSavingAccount(code, name, date, amount, savingDate, rate, term);

        } else if (type.equals("2")) {
            System.out.print("Nhập số thẻ: ");
            String cardNumber = scanner.nextLine();
            System.out.print("Nhập số tiền trong tài khoản: ");
            double balance = Double.parseDouble(scanner.nextLine());

            if (!ValidationUtils.isPositiveNumber(balance)) {
                System.out.println("Lỗi: Số tiền trong tài khoản phải là số dương!");
                return;
            }
            service.addPaymentAccount(code, name, date, cardNumber, balance);
        } else {
            System.out.println("Loại tài khoản không hợp lệ.");
        }
    }

    private static void deleteAccount() {
        System.out.print("Nhập Mã tài khoản cần xóa: ");
        String code = scanner.nextLine();

        System.out.print("Bạn có chắc chắn muốn xóa? (Yes/No): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("Yes")) {
            try {
                service.deleteAccount(code);
                service.displayAllAccounts();
            } catch (NotFoundBankAccountException e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        } else {
            System.out.println("Hủy thao tác xóa. Trở về menu chính.");
        }
    }

    private static void searchAccount() {
        System.out.print("Nhập Mã tài khoản hoặc Tên chủ tài khoản cần tìm: ");
        String keyword = scanner.nextLine();
        service.searchAccount(keyword);
    }
}
