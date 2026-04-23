package university;
public class Teacher extends Person {

    private String department;
    private int degree;
    private float experience;
    private String contacts;

    public Teacher(String fullName, int schedule, String department, int degree, float experience, String contacts) {
        super(fullName,schedule);
        this.department = department;
        this.degree = degree;
        this.experience = experience;
        this.contacts = contacts;
    }

    public void changeDepartment(String department) {
        this.department = department;
    }

    public void teach() {
        System.out.println(fullName + " is teaching");
    }

    @Override
    public void work() {
        System.out.println(fullName + " is working as teacher");
    }
    @Override
    public void info() {
        System.out.println("Teacher: " + fullName);
    }
    @Override
    public void performRole() {
        System.out.println(fullName + " performs teaching role");
    }
    @Override
    public String toString() {
        return "Teacher: " + fullName + ", dept=" + department;
    }
}