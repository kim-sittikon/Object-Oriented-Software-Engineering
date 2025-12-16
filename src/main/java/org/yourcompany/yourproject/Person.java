package org.yourcompany.yourproject;

public class Person {

    private final String idCard;
    private final String name;
    private final String gender;

    public Person(String idCard, String name, String gender) {
        this.idCard = idCard;
        this.name = name;
        this.gender = gender;
    }

    public String getIdCard() { return idCard; }
    public String getName() { return name; }
    public String getGender() { return gender; }
}