package org.yourcompany.yourproject;

public class Account extends Person implements ATMAction {
    private final String accountId;
    private final String password;
    private double balance; // balance ไม่เป็น final เพราะยอดเงินเปลี่ยนค่าได้

    public Account(String idCard, String name, String gender, 
                   String accountId, String password, double balance) {
        super(idCard, name, gender);
        this.accountId = accountId;
        this.password = password;
        this.balance = balance;
    }

    public String getAccountId() { return accountId; }
    
    public boolean validatePassword(String inputPass) {
        return this.password.equals(inputPass);
    }

    // --- ส่วนของ Interface ATMAction ---

    @Override
    public double checkBalance() {
        return this.balance;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    @Override
    public boolean transfer(Account target, double amount) {
        // กฎ: ปลายทางต้องมีตัวตน, ไม่ใช่โอนให้ตัวเอง, เงินต้องพอ
        if (target != null && !target.getAccountId().equals(this.accountId) && amount > 0 && amount <= balance) {
            this.withdraw(amount);  // หักเงินเรา
            target.deposit(amount); // เพิ่มเงินเขา
            return true;
        }
        return false;
    }
}