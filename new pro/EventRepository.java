
public interface EventRepository {
    boolean addEvent(Event event);
    Event findEventById(int eventId);
    Event[] findAllEvents();
    boolean registerAttendee(int eventId, int memberId);
    int[] getAttendeeIds(int eventId);
}
