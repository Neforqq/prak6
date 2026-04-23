package university;

public abstract class Service {

    protected String name;

    public Service(String name) {
        this.name = name;
    }

    public static void printInfo() {
        System.out.println("Service.printInfo()");
    }

    public abstract void execute();
    public abstract void start();
    public abstract void stop();
}