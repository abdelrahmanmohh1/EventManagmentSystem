package com.mycompany.eventmanagementsystem;
//registeration ties between attendee and session
public class Registration {

    private String registrationId; //we need registration id to identify the registration
    private String attendeeId; //we need to know the attendee id to know which attendee registered this session
    private String sessionId; //we need to know the session id to know which session the attendee registered

    public Registration(String registrationId, String attendeeId, String sessionId) {
        setRegistrationId(registrationId);
        setAttendeeId(attendeeId);    //constructor and we use set() instead pf this.attribute to do validation through setters
        setSessionId(sessionId);
    }
//geters and setters
    public String getRegistrationId() { //getter
        return registrationId;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = requireText(registrationId, "Registration ID"); //reuiretext is a validation checks that the value is valid before storing it
    }

    public String getAttendeeId() {
        return attendeeId;
    }

    public void setAttendeeId(String attendeeId) {
        this.attendeeId = requireText(attendeeId, "Attendee ID"); //reuiretext is a validation checks that the value is valid before storing it
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = requireText(sessionId, "Session ID");
    }

    public boolean matches(String attendeeId, String sessionId) { //this is a method used to check wether a certain attendee is already registered for this session
        return this.attendeeId.equalsIgnoreCase(attendeeId)    //it prevents the same attendee from registering for the same session twice
                && this.sessionId.equalsIgnoreCase(sessionId);
    }

    public String toFileString() {
        return registrationId + "|" + attendeeId + "|" + sessionId; //its job is to convert the Registration object into a String
                                                                    //this is called serialization converting an object into a format that can be stored.
    }

    public static Registration fromFileString(String line) { //the opposite method of to filestring this method takes the saved string and reconstructs it into a registration object
        if (line == null || line.trim().isEmpty()) {  //checks if the registration is empty      //(deserialization)
            throw new IllegalArgumentException("Empty registration line."); //it tells the program that the provided registration line is invalid
        }
        String[] parts = line.split("\\|", -1); //spliting the string (-1)tells java to preserve trailing empty elements
        if (parts.length != 3) {
            throw new IllegalArgumentException("Bad registration line: " + line);
        }
        return new Registration(parts[0], parts[1], parts[2]);
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty."); //This is a helper method that checks whether a value is valid before storing it is used by all three setters

        }
        if (value.contains("|")) {
            throw new IllegalArgumentException(fieldName + " cannot contain the '|' character."); //we do this prevent the | because this would make split work incorrectly
        }
        return value.trim(); //removes white space from beginning and end
    }
    //these methods are inherted from a java class called object

    @Override
    public boolean equals(Object o) { //equals default implementation is to check wether two objects have the same refrence
        
        if (this == o) {
            return true;        //we did a method override where we are basically saying that any two objects with the same registeration id are equal to each other
        }
        if (o == null || getClass() != o.getClass()) { //if the two objects are not in registeration class return false (this is the first obj and o is the sec obj so if the sec obj=null return false
            return false;
        }
        return registrationId.equalsIgnoreCase(((Registration) o).registrationId); //casting
    }

    @Override //if two objects are equal according to equals method they must have the same hashcode
    public int hashCode() {
        return registrationId.toLowerCase().hashCode(); //this is to make sure that the objects that we consider equal by equals method have the same hashcode
    }

    @Override //java object class already has a tostring method but it doesnt display objects data in the best way this why we override it and do this
    public String toString() {
        return "Registration{registrationId='" + registrationId + "', attendeeId='" + attendeeId
                + "', sessionId='" + sessionId + "'}";
    }
}
//in the end two objects cant have the same reg id the eventmanager has validation rules against this equals only compares
