
public class InMemoryEventRepository implements EventRepository {
    private Event[] events = new Event[5];
    private int size;

    public boolean addEvent(Event event) {
        if (findEventById(event.getEventId()) != null) return false;
        if (size == events.length) {
            Event[] bigger = new Event[events.length * 2];
            for (int i = 0; i < size; i++) bigger[i] = events[i];
            events = bigger;
        }
        events[size++] = event;
        return true;
    }

    public Event findEventById(int id) {
        for (int i = 0; i < size; i++) if (events[i].getEventId() == id) return events[i];
        return null;
    }

    public Event[] findAllEvents() {
        Event[] copy = new Event[size];
        for (int i = 0; i < size; i++) copy[i] = events[i];
        return copy;
    }

    public boolean registerAttendee(int eventId, int memberId) {
        Event event = findEventById(eventId);
        return event != null && event.addAttendee(memberId);
    }

    public int[] getAttendeeIds(int eventId) {
        Event event = findEventById(eventId);
        return event == null ? new int[0] : event.getAttendeeIds();
    }
}
