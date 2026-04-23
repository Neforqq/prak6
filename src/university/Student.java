package university;

public class Student extends Person {

    private int studentId;
    private String faculty;
    private String group;
    private String studyForm;
    private int grade;
    private int attendance;

    public Student(String fullName, int schedule, int studentId, String faculty, String group, String studyForm) {
        super(fullName, schedule);
        this.studentId = studentId;
        this.faculty = faculty;
        this.group = group;
        this.studyForm = studyForm;
        this.grade = 0;
        this.attendance = 0;
    }

    public void addGrade(int value) {
        this.grade += value;
    }

    public void addAttendance(int value) {
        this.attendance += value;
    }

    public boolean isPassing() {
        return grade >= 60 && attendance >= 70;
    }

    public void study() {
        System.out.println(fullName + " is studying");
    }
    @Override
    public void work() {
            System.out.println(fullName + " is studying (student work)");
        }
    @Override
    public void info() {
        System.out.println("Student: " + fullName);
    }
    @Override
    public void performRole() {
        System.out.println(fullName + " performs student role");
    }
            @Override
    public String toString() {
        return "Student: " + fullName +
                ", group=" + group +
                ", grade=" + grade +
                ", attendance=" + attendance;
    }
}
