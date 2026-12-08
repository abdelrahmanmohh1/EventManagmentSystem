
public class Attendee extends Person {

    public static final String ROLE = "ATTENDEE";

    public Attendee(String attendeeId, String name, String email) {
        super(attendeeId, name, email);
    }

    @Override
    public String getRole() {
        return ROLE;
    }

    @Override
    public String getDetails() {
        return "";
    }

    @Override
    public String[] getMenuOptions() {
        return new String[] {
            "Browse events and sessions",
            "Register for a session",
            "View my schedule",
            "View available sessions",
            "Logout"
        };
    }

    @Override
    public String toFileString() {
        return ROLE + DELIMITER + getId() + DELIMITER + getName() + DELIMITER + getEmail();
    }
}
