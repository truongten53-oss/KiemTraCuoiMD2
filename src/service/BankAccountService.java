package service;

import exception.NotFoundBankAccountException;
import model.BankAccount;
import model.PaymentAccount;
import model.SavingAccount;
import utils.FileUtils;

import java.util.List;

public class BankAccountService {

    public void displayAllAccounts() {
        List<BankAccount> accounts = FileUtils.readFromFile();
        if (accounts.isEmpty()) {
            System.out.println("Danh sách tài khoản trống.");
            return;
        }
        for (BankAccount account : accounts) {
            System.out.println(account.toString());
        }
    }

    public void addSavingAccount(String code, String name, String date, double amount, String savingDate, double rate, int term) {
        List<BankAccount> accounts = FileUtils.readFromFile();
        int newId = accounts.isEmpty() ? 1 : accounts.get(accounts.size() - 1).getId() + 1;

        SavingAccount newAccount = new SavingAccount(newId, code, name, date, amount, savingDate, rate, term);
        accounts.add(newAccount);
        FileUtils.writeToFile(accounts);
        System.out.println("Thêm mới tài khoản tiết kiệm thành công!");
    }

    public void addPaymentAccount(String code, String name, String date, String cardNumber, double balance) {
        List<BankAccount> accounts = FileUtils.readFromFile();
        int newId = accounts.isEmpty() ? 1 : accounts.get(accounts.size() - 1).getId() + 1;

        PaymentAccount newAccount = new PaymentAccount(newId, code, name, date, cardNumber, balance);
        accounts.add(newAccount);
        FileUtils.writeToFile(accounts);
        System.out.println("Thêm mới tài khoản thanh toán thành công!");
    }

    public void deleteAccount(String accountCode) throws NotFoundBankAccountException {
        List<BankAccount> accounts = FileUtils.readFromFile();
        BankAccount targetAccount = null;

        for (BankAccount acc : accounts) {
            if (acc.getAccountCode().equals(accountCode)) {
                targetAccount = acc;
                break;
            }
        }

        if (targetAccount == null) {
            throw new NotFoundBankAccountException("Tài khoản không tồn tại.");
        }

        accounts.remove(targetAccount);
        FileUtils.writeToFile(accounts);
        System.out.println("Đã xóa tài khoản thành công!");
    }

    public void searchAccount(String keyword) {
        List<BankAccount> accounts = FileUtils.readFromFile();
        boolean found = false;
        String lowerKeyword = keyword.toLowerCase();

        for (BankAccount acc : accounts) {
            if (acc.getAccountCode().toLowerCase().contains(lowerKeyword) ||
                    acc.getAccountName().toLowerCase().contains(lowerKeyword)) {
                System.out.println(acc.toString());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy tài khoản nào khớp với từ khóa.");
        }
    }
}