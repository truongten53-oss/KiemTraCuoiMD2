package model;

public class PaymentAccount extends BankAccount {
    private String cardNumber;
    private double balance;

    public PaymentAccount(int id, String accountCode, String accountName, String creationDate,
                          String cardNumber, double balance) {
        super(id, accountCode, accountName, creationDate);
        this.cardNumber = cardNumber;
        this.balance = balance;
    }

    @Override
    public String toCSV() {
        return id + "," + accountCode + "," + accountName + "," + creationDate + ","
                + cardNumber + "," + balance;
    }

    @Override
    public String toString() {
        return super.toString() + ", Số thẻ: " + cardNumber + ", Số dư: " + balance + " (Thanh toán)";
    }
}