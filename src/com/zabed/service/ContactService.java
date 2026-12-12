package com.zabed.service;

import java.util.ArrayList;

import com.zabed.exception.DuplicateContactException;
import com.zabed.model.Contact;

public class ContactService {
    private ArrayList<Contact> contacts = new ArrayList<>();

    // Add Contact
    public void addContact(Contact contact) throws DuplicateContactException{

        for(Contact existingContact : contacts){
            if(existingContact.getPhoneNumber().equals(contact.getPhoneNumber())){
                throw new DuplicateContactException(
                    "Contact with this phone number already exists!");
            }
        }
        contacts.add(contact);
        System.out.println("Contact added successful");
    }

    // View All Contacts
    public void viewContacts(){
        if(contacts.isEmpty()){
            System.out.println("No Contact found");
            return;
        }

        for (Contact contact : contacts) {
            System.out.println("---------------------------");
            System.out.println(contact);
            System.out.println("---------------------------");
        }
    }

    // Searching
    public Contact searchContact(String phone){
        for (Contact contact : contacts) {
            if(contact.getPhoneNumber().equals(phone)){
                return contact;
            }
        }
        return null;
    }

    // Delete
    public void deleteContact(String phone){
        Contact contact = searchContact(phone);

        if(contact != null){
            contacts.remove(contact);
            System.out.println("Contact deleted successfully");
        }
        else{
            System.out.println("no contact found");
        }
    }

    // Update
    public void updateContact(String phone, String name, String email){
        Contact contact = searchContact(phone);
        
        if(contact != null){
            contact.setName(name);
            contact.setEmail(email);

            System.out.println("Updated Successful");
        }
        else{
            System.out.println("there is no contact saved in this phone number");
        }
    }

    // Getter
    public ArrayList<Contact> getContacts() {
        return contacts;
    }
    // Setter
    public void setContacts(ArrayList<Contact> contacts) {
        this.contacts = contacts;
    }

    
}