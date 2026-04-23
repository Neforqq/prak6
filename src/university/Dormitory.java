package university;

public class Dormitory extends Room {

    private int floor;
    private boolean furniture;
    private int bathroom;

    public Dormitory(int number, int capacity, int floor, boolean furniture, int bathroom) {
        super(number, capacity);
        this.floor = floor;
        this.furniture = furniture;
        this.bathroom = bathroom;
    }

    @Override
    public void use() {
        System.out.println("Dormitory room " + number + " is used for living");
    }
    @Override
    public void occupy() {
        System.out.println("Dormitory " + number + " occupied");
    }
    @Override
    public void free() {
        System.out.println("Dormitory " + number + " free");
    }
    public void settle() {
        System.out.println("Settling into room " + number);
    }

    void checkPlaces() {
        System.out.println("Checking places in room " + number);
    }

    @Override
    public String toString() {
        return "Dorm room=" + number;
    }
}