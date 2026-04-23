package university;

public abstract class Room {

    protected int number;
    protected int capacity;

    public Room(int number, int capacity) {
        this.number = number;
        this.capacity = capacity;
    }
   public static void printInfo() {
        System.out.println("Room.printInfo()");
    }

    public abstract void use();
    public abstract void occupy();
    public abstract void free();
}