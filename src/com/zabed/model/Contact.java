package com.zabed.model;

public class Contact {

    private String name;
    private String phoneNumber;
    private String email;

    public Contact(){

    }

    public Contact(String name, String phoneNumber, String email){
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Display
    // public void display(){
    //     System.out.println("---Contact Details---");
    //     System.out.println("Name: " + name);
    //     System.out.println("Phone Number: " + phoneNumber);
    //     System.out.println("Email: " + email);
    // }

    @Override
    public String toString(){ 
        return " Name  : " + name +
                "\n Phone : " + phoneNumber +
                "\n Email : " + email;
    }
    //Every java class automatically extends Object class,
    // The Object class already has toString() method
    // Thats why we are overriding this method
}