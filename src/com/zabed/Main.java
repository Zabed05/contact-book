package com.zabed;

import com.zabed.model.Contact;
import com.zabed.service.ContactService;
import com.zabed.util.InputValidator;
import com.zabed.exception.DuplicateContactException;
import com.zabed.file.FileManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactService service = new ContactService();
        FileManager fileManager = new FileManager();

        // load contacts from the file
        service.setContacts(fileManager.loadContacts()); 

        // Menu
        int choice;
        do{
            System.out.println("============================");
            System.out.println("\tCONTACT BOOK");
            System.out.println("============================");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Save Contact");
            System.out.println("7. Exit");
            System.out.println("Enter your choice");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1: 
                    System.out.println("Enter Name: ");
                    String name = sc.nextLine();
                    if(!InputValidator.isValidName(name)){
                        System.out.println("Invalid name!");
                        break;
                    }

                    System.out.println("Enter Phone number: ");
                    String phone = sc.nextLine();
                    if(!InputValidator.isValidPhone(phone)){
                        System.out.println("phone must contain exactly 10 digits(0-9)");
                        break;
                    }

                    System.out.println("Enter Email: ");
                    String email = sc.nextLine();
                    if(!InputValidator.isValidEmail(email)){
                        System.out.println("Invalid email!");
                        break;
                    }
                    
                    try {
                        Contact contact = new Contact(name, phone, email);
                        service.addContact(contact);
                    } 
                    catch(DuplicateContactException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2: 
                    service.viewContacts();
                    break;

                case 3: 
                    System.out.println("Enter the Phone number which you want to search");
                    phone =  sc.nextLine();

                    Contact found = service.searchContact(phone);
                    if(found == null){
                        System.out.println("Contact not found");
                    }
                    else{
                        System.out.println(found);
                    }
                   break;

                case 4: 
                    System.out.println("Enter the Phone number which you want to Update");
                    phone = sc.nextLine();

                    System.out.println("Enter updated name: ");
                    name = sc.nextLine();
                    System.out.println("Enter email: ");
                    email = sc.nextLine();

                    service.updateContact(phone, name, email);
                    break;

                case 5:
                    System.out.println("Enter the Phone number For delete");
                    phone = sc.nextLine();

                    service.deleteContact(phone);
                    break;

                case 6:
                    fileManager.saveContacts(service.getContacts());
                    break;

                case 7:
                    fileManager.saveContacts(service.getContacts());
                    System.out.println("THANK YOU");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
        while (choice != 7);

        sc.close();
    }
}