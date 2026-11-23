public class Session {

    private int sessionId;

    private String title;

    private int speakerId;

    private String timeSlot;

    private int capacity; 

    public Session(int sessionId, String title,

                  int speakerId, String timeSlot, int capacity) {

        this.sessionId = sessionId;

        this.title = title;

        this.speakerId = speakerId;

        this.timeSlot = timeSlot;

        this.capacity = capacity;

    }
    public int getSessionId() {

        return sessionId;

    }

    public String getTitle() {

        return title;

    }

    public int getSpeakerId() {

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