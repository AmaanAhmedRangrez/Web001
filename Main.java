import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Event> events = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static Student loggedInStudent = null;


    public static void main(String[] args) {

        // sample events
        events.add(new Event("Tech Fest", "12-03-2026", 2));
        events.add(new Event("Hackathon", "20-03-2026", 3));

        showHomePage();
    }

    public static void showHomePage() {
        while (true) {
            System.out.println("\n===== College Event Management =====");
            System.out.println("1. View Events");
            System.out.println("2. Login");
            System.out.println("3. Signup");
            System.out.println("4. Exit");
            System.out.println("5. Register for Event");
            System.out.println("6. Logout");
            System.out.println("7. My Registered Events");

           
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    viewEvents();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    signup();
                    break;
                case 4:
                    System.exit(0);
                case 5:
                     registerForEvent();
                     break;
                case 6:
                     logout();
                     break;
                case 7:
                     showMyEvents();
                     break;

    
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public static void viewEvents() {
        System.out.println("\nAvailable Events:");
        for (int i = 0; i < events.size(); i++) {
            Event e = events.get(i);
            System.out.println((i + 1) + ". " + e.getName()
                    + " | Seats left: " + e.seatsLeft());
        }
    }

    public static void signup() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        students.add(new Student(name, email, password));
        System.out.println("Signup successful!");
    }

    public static void login() {
    System.out.print("Enter Email: ");
    String email = sc.nextLine();
    System.out.print("Enter Password: ");
    String password = sc.nextLine();

    for (Student s : students) {   // ← s is created HERE
        if (s.getEmail().equals(email) &&
            s.getPassword().equals(password)) {

            loggedInStudent = s;
            System.out.println("Welcome " + s.getName());
            return;
        }
    }

    System.out.println("Invalid credentials");
}

    //Register login
    public static void registerForEvent() {

    //UPdate 
    if (loggedInStudent == null) {
    System.out.println("Please login first.");
    return;
}

    //***** 
    viewEvents();
    System.out.print("Select event number: ");
    int choice = sc.nextInt();
    sc.nextLine();

    if (choice < 1 || choice > events.size()) {
        System.out.println("Invalid event");
        return;
    }

    Event e = events.get(choice - 1);

    //@@@@@@@@@@@@@
        if (e.hasSeat()) {
    e.register();
    loggedInStudent.addEvent(e);
    System.out.println("Registered successfully!");
}

    //@@@@@@@@@@@@@
    if (e.hasSeat()) {
        e.register();
        System.out.println("Registered successfully!");
    } else {
        System.out.println("No seats available.");
    }
}


public static void logout() {
    loggedInStudent = null;
    System.out.println("Logged out successfully.");
}


//My Registered Event 
public static void showMyEvents() {
    if (loggedInStudent == null) {
        System.out.println("Please login first.");
        return;
    }

    System.out.println("My Events:");
    for (Event e : loggedInStudent.getRegisteredEvents()) {
        System.out.println("- " + e.getName());
    }
}


}

