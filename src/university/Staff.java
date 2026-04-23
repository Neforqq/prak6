package university;

public class Staff extends Person {

    private String position;
    private String workArea;
    private float experience;

    public Staff(String fullName, int schedule, String position, String workArea, float experience) {
        super(fullName, schedule);
        this.position = position;
        this.workArea = workArea;
        this.experience = experience;
    }

    public void increaseExperience(float years) {
        this.experience += years;
    }

    @Override
    public void work() {
        System.out.println(fullName + " is working in " + workArea);
    }
    @Override
    public void info() {
        System.out.println("Staff: " + fullName);
    }
    @Override
    public void performRole() {
        System.out.println(fullName + " performs staff duties");
    }

    void internalReport() {
        System.out.println("Internal report from staff: " + fullName);
    }

    @Override
    public String toString() {
        return "Staff: " + fullName + ", position=" + position;
    }
}
