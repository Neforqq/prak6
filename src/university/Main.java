package university;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("Ivan Ivanov", 1, 1, "IT", "TO-21", "денна");
        Teacher t1 = new Teacher("Dr. Smith", 2, "IT", 1, 10, "123");
        Staff st1 = new Staff("Admin User", 3, "Manager", "Office", 5);

        ArrayList<Person> people = new ArrayList<>();
        people.add(s1);
        people.add(t1);
        people.add(st1);

        System.out.println("=== PERSON WORK ===");
        for (Person p : people) {
            p.work();
        }

        Classroom c1 = new Classroom(101, 30, "Lecture", "Projector", 0);
        Dormitory d1 = new Dormitory(201, 3, 2, true, 1);

        ArrayList<Room> rooms = new ArrayList<>();
        rooms.add(c1);
        rooms.add(d1);

        System.out.println("\n=== ROOM USAGE ===");
        for (Room r : rooms) {
            r.use();
        }

        Library lib = new Library("Main Library", 100);
        Portal portal = new Portal("Student Portal", "user1", 1, "schedule", 2, new String[]{"alert"});
        CanteenMenu menu = new CanteenMenu("Canteen", 20240401, new String[]{"Soup"}, new int[]{200}, 1, 50);

        ArrayList<Service> services = new ArrayList<>();
        services.add(lib);
        services.add(portal);
        services.add(menu);

        System.out.println("\n=== SERVICES ===");
        for (Service s : services) {
            s.execute();
        }

        System.out.println("\n=== PACKAGE METHODS ===");
        t1.teach();
        st1.internalReport();
        c1.maintenanceCheck();

        System.out.println("\n===  INFO  ===");

        Student s2 = ObjectFactory.createStudent();
        Teacher t2 = ObjectFactory.createTeacher();
        Classroom c2 = ObjectFactory.createClassroom();
        Library lib2 = ObjectFactory.createLibrary();

        DataStorage.addPerson(s2);
        DataStorage.addPerson(t2);
        DataStorage.addRoom(c2);
        DataStorage.addService(lib2);

        s2.work();
        t2.work();
        c2.use();
        lib2.execute();

        Person.printInfo();
        Room.printInfo();
        Service.printInfo();

        System.out.println("\n=== POLYMORPHISM ===");


        Person p = new Student("Test Student", 1, 1, "IT", "T1", "денна");
        p.work();

        Room r = new Classroom(999, 20, "Lab", "PC", 0);
        r.use();

        Service srv = new Library("Test Library", 10);
        srv.execute();
    }

}