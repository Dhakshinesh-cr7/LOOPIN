
public class Event {
    private final int eventId;
    private final String eventName;
    private final String location;
    private final int[] attendeeIds;
    private int attendeeCount;

    public Event(int eventId, String eventName, String location, int capacity) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.location = location;
        this.attendeeIds = new int[capacity];
        this.attendeeCount = 0;
    }

    public int getEventId() { return eventId; }
    public String getEventName() { return eventName; }
    public String getLocation() { return location; }

    public boolean addAttendee(int memberId) {
        for (int i = 0; i < attendeeCount; i++) if (attendeeIds[i] == memberId) return false;
        if (attendeeCount == attendeeIds.length) return false;
        attendeeIds[attendeeCount++] = memberId;
        return true;
    }

    public int[] getAttendeeIds() {
        int[] copy = new int[attendeeCount];
        for (int i = 0; i < attendeeCount; i++) copy[i] = attendeeIds[i];
        return copy;
    }
}
