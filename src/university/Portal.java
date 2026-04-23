package university;

public class Portal extends Service {

    private String login;
    private int access;
    private String schedule;
    private int courseAccess;
    private String[] alerts;

    public Portal(String name, String login, int access, String schedule, int courseAccess, String[] alerts) {
        super(name);
        this.login = login;
        this.access = access;
        this.schedule = schedule;
        this.courseAccess = courseAccess;
        this.alerts = alerts;
    }

    public String getLogin() {
        return login;
    }

    public void sendMessage() {
        System.out.println("Message sent from " + login);
    }

    void viewGrades() {
        System.out.println("Viewing grades...");
    }

    @Override
    public void execute() {
        System.out.println("Portal service is working");
    }
    @Override
    public void start() {
        System.out.println("Portal started");
    }
    @Override
    public void stop() {
        System.out.println("Portal stopped");
    }

    @Override
    public String toString() {
        return "Portal user=" + login;
    }
}