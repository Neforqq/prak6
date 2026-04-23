package university;

public abstract class Person {

    protected String fullName;
    protected int schedule;

    public Person(String fullName, int schedule) {
        this.fullName = fullName;
        this.schedule = schedule;
    }

    public static void printInfo() {
        System.out.println("Person.printInfo()");
    }

    public abstract void work();
    public abstract void info();
    public abstract void performRole();
}