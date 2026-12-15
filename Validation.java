package com.mycompany.eventmanagementsystem;
// This class is used to validate text inputs.
public final class Validation {


    
 // Private constructor prevents creating objects from this class.
    private Validation() { }


    // Checks that the text is not empty and does not contain '|'
    public static String requireText(String value, String fieldName) {


         // Check if the value is null or empty.
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        if (value.contains("|")) {
            throw new IllegalArgumentException(fieldName + " cannot contain the '|' character.");  }



        // Return the valid text after removing extra spaces.
        return value.trim();
    }
}
