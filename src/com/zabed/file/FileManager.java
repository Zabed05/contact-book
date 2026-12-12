package com.zabed.file;

import java.io.*;
import java.util.ArrayList;

import com.zabed.model.Contact;

public class FileManager {
    private static final String FILE_NAME = "../../../data/contacts.txt";

    // save contacts to file
    public void saveContacts(ArrayList<Contact> contacts){
        try(BufferedWriter bWriter = new BufferedWriter(new FileWriter(FILE_NAME))){
            for (Contact contact : contacts) {
                bWriter.write(
                    contact.getName() + ","
                    + contact.getPhoneNumber() + ","
                    + contact.getEmail()
                );
                bWriter.newLine();
            }
            System.out.println("Contacts saved successfully");
        }
        catch(IOException e){
            System.out.println("Error!!");
        }
    }

    // load from file
    public ArrayList<Contact> loadContacts(){
        ArrayList<Contact> contacts = new ArrayList<>();

        try(BufferedReader bReader = new BufferedReader(new FileReader(FILE_NAME))){
            String line; // this variable stores one line at a time
            while((line = bReader.readLine()) != null){ // reading line until its null
                
                // Skip empty lines
                if(line.trim().isEmpty()){
                    continue;
                }

                String[] data = line.split(",");

                    // Validate data
                    if(data.length != 3){
                        System.out.println("Invalid contact record: " + line);
                        continue;
                    }
                
                Contact contact = new Contact(
                    data[0],
                    data[1],
                    data[2]
                );
                contacts.add(contact);
            }
            System.out.println("Contacts loaded: " + contacts.size());
        }
        catch (IOException e){
            System.out.println("Error loading contacts: " + e.getMessage());
        }

        return contacts;
    }
}