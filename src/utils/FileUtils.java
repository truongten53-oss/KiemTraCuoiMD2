package utils;

import model.BankAccount;
import model.PaymentAccount;
import model.SavingAccount;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {
    private static final String FILE_PATH = "data/bank_accounts.csv";
    private static final String HEADER = "Id,Mã TK,Tên chủ TK,Ngày tạo,Số tiền/Số thẻ,Ngày gửi/Số dư,Lãi suất,Kỳ hạn";

    public static void writeToFile(List<BankAccount> accounts) {
        File file = new File("data");
        if (!file.exists()) file.mkdirs();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            bw.write(HEADER);
            bw.newLine();
            for (BankAccount account : accounts) {
                bw.write(account.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    public static List<BankAccount> readFromFile() {
        List<BankAccount> accounts = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) return accounts;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 8) {
                    accounts.add(new SavingAccount(
                            Integer.parseInt(data[0]), data[1], data[2], data[3],
                            Double.parseDouble(data[4]), data[5], Double.parseDouble(data[6]), Integer.parseInt(data[7])
                    ));
                } else if (data.length == 6) {
                    accounts.add(new PaymentAccount(
                            Integer.parseInt(data[0]), data[1], data[2], data[3],
                            data[4], Double.parseDouble(data[5])
                    ));
                }
            }
        } catch (Exception e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
        return accounts;
    }
}