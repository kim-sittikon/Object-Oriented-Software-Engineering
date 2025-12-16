package org.yourcompany.yourproject; 

import java.util.Scanner;

public class App { 

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            
            // --- Step 0: Manager Setup (ทำครั้งเดียวตอนเปิดเครื่อง) ---
            System.out.println("=== SYSTEM SETUP: CREATE MANAGER ===");
            System.out.print("Manager ID Card: "); String mId = scanner.nextLine();
            System.out.print("Manager Name: "); String mName = scanner.nextLine();
            System.out.print("Manager Gender: "); String mGen = scanner.nextLine();
            System.out.print("Set Login ID: "); String mLogin = scanner.nextLine();
            System.out.print("Set Password: "); String mPass = scanner.nextLine();
            
            Manager manager = new Manager(mId, mName, mGen, mLogin, mPass);
            
            // --- Step 0.5: Manager Login ---
            boolean isManagerLoggedIn = false;
            while (!isManagerLoggedIn) {
                System.out.println("\n=== MANAGER LOGIN ===");
                System.out.print("Login ID: "); String inId = scanner.nextLine();
                System.out.print("Password: "); String inPass = scanner.nextLine();
                
                if (manager.validateLogin(inId, inPass)) {
                    isManagerLoggedIn = true;
                    System.out.println("Login Success! Welcome " + manager.getName());
                } else {
                    System.out.println("Incorrect! Try again.");
                }
            }

            // --- Step 1: Input Data (สร้างบัญชีลูกค้า) ---
            ATM atm = new ATM(5); 
            System.out.print("\nStep 1. Enter number of accounts (max 5): ");
            while (!scanner.hasNextInt()) { scanner.next(); }
            int n = scanner.nextInt();
            scanner.nextLine(); 
            if (n > 5) n = 5;

            for (int i = 0; i < n; i++) {
                System.out.println("\n--- Create Account " + (i + 1) + " ---");
                System.out.print("Citizen ID: "); String pId = scanner.nextLine();
                System.out.print("Name: "); String pName = scanner.nextLine();
                System.out.print("Gender: "); String pGen = scanner.nextLine();
                System.out.print("Account ID: "); String accId = scanner.nextLine();
                System.out.print("Password: "); String accPass = scanner.nextLine();
                System.out.print("Balance: "); 
                while (!scanner.hasNextDouble()) { scanner.next(); }
                double bal = scanner.nextDouble();
                scanner.nextLine(); 

                atm.addAccount(new Account(pId, pName, pGen, accId, accPass, bal));
            }

            // ==========================================
            // Loop ใหญ่ของระบบ ATM (เพื่อให้กลับมา Login ได้เสมอ)
            // ==========================================
            while (true) {
                
                // --- Step 2: User Login Loop ---
                Account currentUser = null;
                while (currentUser == null) {
                    System.out.println("\n===========================");
                    System.out.println("   Welcome to ATM System   ");
                    System.out.println("===========================");
                    System.out.print("Login - Enter Account ID: "); String loginId = scanner.nextLine();
                    System.out.print("Login - Enter Password: "); String loginPass = scanner.nextLine();

                    currentUser = atm.login(loginId, loginPass);

                    if (currentUser != null) {
                        System.out.println("\nLogin Success! Welcome " + currentUser.getName());
                    } else {
                        System.out.println("Error: Invalid ID or Password.");
                    }
                }

                // --- Step 3: Menu Loop ---
                boolean isRunning = true;
                while (isRunning) {
                    System.out.println("\n--- ATM Menu ---");
                    System.out.println("1.Balance, 2.Withdraw, 3.Deposit, 4.Transfer, 5.Logout"); // เปลี่ยนชื่อเมนูให้ชัดเจน
                    System.out.print("Choose: ");
                    
                    if (scanner.hasNextInt()) {
                        int choice = scanner.nextInt();
                        scanner.nextLine(); 
                        
                        switch (choice) {
                            case 1 -> System.out.println("Balance: " + currentUser.checkBalance());
                            case 2 -> {
                                System.out.print("Amount to Withdraw: ");
                                if (scanner.hasNextDouble()) {
                                    double amount = scanner.nextDouble();
                                    scanner.nextLine();
                                    if (currentUser.withdraw(amount)) System.out.println("Success! New Balance: " + currentUser.checkBalance());
                                    else System.out.println("Failed! Insufficient balance.");
                                } else {
                                    System.out.println("Invalid amount."); scanner.next();
                                }
                            }
                            case 3 -> {
                                System.out.print("Amount to Deposit: ");
                                if (scanner.hasNextDouble()) {
                                    double amount = scanner.nextDouble();
                                    scanner.nextLine();
                                    currentUser.deposit(amount);
                                    System.out.println("Success! New Balance: " + currentUser.checkBalance());
                                } else {
                                    System.out.println("Invalid amount."); scanner.next();
                                }
                            }
                            case 4 -> { 
                                System.out.print("Enter Target Account ID: ");
                                String targetId = scanner.nextLine();
                                Account targetAcc = atm.getAccountById(targetId);
                                
                                if (targetAcc == null) {
                                    System.out.println("Target account not found.");
                                } else if (targetAcc == currentUser) {
                                    System.out.println("Cannot transfer to yourself.");
                                } else {
                                    System.out.print("Amount to Transfer: ");
                                    if (scanner.hasNextDouble()) {
                                        double amount = scanner.nextDouble();
                                        scanner.nextLine();
                                        if (currentUser.transfer(targetAcc, amount)) {
                                            System.out.println("Transfer Success!");
                                            System.out.println("Your Balance: " + currentUser.checkBalance());
                                        } else {
                                            System.out.println("Transfer Failed (Insufficient balance).");
                                        }
                                    } else {
                                        System.out.println("Invalid amount."); scanner.next();
                                    }
                                }
                            }
                            case 5 -> {
                                System.out.println("Logging out...");
                                isRunning = false; // ออกจาก Loop เมนู -> กลับไปเริ่ม Loop Login ใหม่ด้านบน
                            }
                            default -> System.out.println("Invalid option.");
                        }
                    } else {
                        System.out.println("Please enter a number (1-5).");
                        scanner.next();
                    }
                }
            } // จบ Loop ใหญ่ (วนกลับไป Login ใหม่)
        }
    }
}