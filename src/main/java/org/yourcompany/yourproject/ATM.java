package org.yourcompany.yourproject;

public class ATM {
    private final Account[] accounts;
    private int count;

    public ATM(int maxAccounts) {
        this.accounts = new Account[maxAccounts];
        this.count = 0;
    }

    public void addAccount(Account newAccount) {
        if (count < accounts.length) {
            accounts[count] = newAccount;
            count++;
        }
    }

    public Account login(String id, String pass) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountId().equals(id) && 
                accounts[i].validatePassword(pass)) {
                return accounts[i];
            }
        }
        return null;
    }

    // จำเป็นมากสำหรับฟีเจอร์ Transferable
    public Account getAccountById(String id) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountId().equals(id)) {
                return accounts[i];
            }
        }
        return null;
    }
}