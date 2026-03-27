package model;

public class SavingAccount extends BankAccount {
    private double savingsAmount;
    private String savingsDate;
    private double interestRate;
    private int term; // han theo thang

    public SavingAccount(int id, String accountCode, String accountName, String creationDate,
                         double savingsAmount, String savingsDate, double interestRate, int term) {
        super(id, accountCode, accountName, creationDate);
        this.savingsAmount = savingsAmount;
        this.savingsDate = savingsDate;
        this.interestRate = interestRate;
        this.term = term;
    }

    @Override
    public String toCSV() {
        return id + "," + accountCode + "," + accountName + "," + creationDate + ","
                + savingsAmount + "," + savingsDate + "," + interestRate + "," + term;
    }

    @Override
    public String toString() {
        return super.toString() + ", Số tiền gửi: " + savingsAmount + ", Ngày gửi: " + savingsDate
                + ", Lãi suất: " + interestRate + "%, Kỳ hạn: " + term + " tháng (Tiết kiệm)";
    }
}