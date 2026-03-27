package model;

public abstract class BankAccount {
    protected int id;
    protected String accountCode;
    protected String accountName;
    protected String creationDate;

    public BankAccount(int id, String accountCode, String accountName, String creationDate) {
        this.id = id;
        this.accountCode = accountCode;
        this.accountName = accountName;
        this.creationDate = creationDate;
    }

    public int getId() {
        return id;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public String getAccountName() {
        return accountName;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public abstract String toCSV();

    @Override
    public String toString() {
        return "Id: " + id + ", Mã TK: " + accountCode + ", Tên: " + accountName + ", Ngày tạo: " + creationDate;
    }
}