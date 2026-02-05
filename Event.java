public class Event {
    private String name;
    private String date;
    private int maxSeats;
    private int registered;

    public Event(String name, String date, int maxSeats) {
        this.name = name;
        this.date = date;
        this.maxSeats = maxSeats;
        this.registered = 0;
    }

    public String getName() { return name; }
    public boolean hasSeat() { return registered < maxSeats; }
    public void register() { registered++; }
    public int seatsLeft() { return maxSeats - registered; }
}
