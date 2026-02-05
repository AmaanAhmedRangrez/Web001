
import java.util.ArrayList;

public class Student {

private ArrayList<Event> registeredEvents = new ArrayList<>();

public void addEvent(Event e) {
    registeredEvents.add(e);
}

public ArrayList<Event> getRegisteredEvents() {
    return registeredEvents;
}


    private String name;
    private String email;
    private String password;

    public Student(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
}
