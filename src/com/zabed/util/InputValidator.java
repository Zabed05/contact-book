package com.zabed.util;

public class InputValidator {
    
    // Validate Name
    public static boolean isValidName(String name){
        return name != null && !name.trim().isEmpty();
    }

    // Validate Phone number
    public static boolean isValidPhone(String phone){
        return phone != null && phone.matches("[0-9]{10}");
        // [0-9] means any digit from 0 to 9
        // {10} means exactly 10 digit
    }

    // Validate email
    public static boolean isValidEmail(String email){
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9+_.-]+$";

        return email != null && email.matches(emailRegex);
    }
}
