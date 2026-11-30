public class Session {

    private String sessionId;

    private String title;

    private String speakerId;

    private String timeSlot;

    private int capacity;

    public Session(String sessionId, String title,

                   String speakerId, String timeSlot, int capacity) {

        this.sessionId = sessionId;

        this.title = title;

        this.speakerId = speakerId;

        this.timeSlot = timeSlot;

        this.capacity = capacity;

    }
    public String getSessionId() {

        return sessionId;

    }

    public String getTitle() {

        return title;

    }

    public String getSpeakerId() {

        return speakerId;

    }

    public String getTimeSlot() {

        return timeSlot;

    }

    public int getCapacity() {

        return capacity;

    }
    @Override

    public String toString() {

        return "Session ID: " + sessionId

                + "\nTitle: " + title

                + "\nSpeaker ID: " + speakerId

                + "\nTime Slot: " + timeSlot

                + "\nCapacity: " + capacity;

    }

}