package org.yourcompany.yourproject;

public class Manager extends Person {
    private final String loginId;
    private final String password;

    public Manager(String idCard, String name, String gender, String loginId, String password) {
        super(idCard, name, gender); // ส่งค่าไปที่ Person
        this.loginId = loginId;
        this.password = password;
    }

    public boolean validateLogin(String inputId, String inputPass) {
        return this.loginId.equals(inputId) && this.password.equals(inputPass);
    }
}