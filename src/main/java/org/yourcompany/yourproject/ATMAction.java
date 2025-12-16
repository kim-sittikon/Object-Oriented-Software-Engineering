package org.yourcompany.yourproject;

public interface ATMAction {
    double checkBalance();              // Checkable (ตรวจสอบเงิน)
    boolean withdraw(double amount);    // Withdrawable (ถอนเงิน)
    void deposit(double amount);        // Depositeable (ฝากเงิน)
    boolean transfer(Account target, double amount); // Transferable (โอนเงิน)
}