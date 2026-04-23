package university;

public class CanteenMenu extends Service {

    private int date;
    private String[] menu;
    private int[] calories;
    private int options;
    private int price;

    public CanteenMenu(String name, int date, String[] menu, int[] calories, int options, int price) {
        super(name);
        this.date = date;
        this.menu = menu;
        this.calories = calories;
        this.options = options;
        this.price = price;
    }

    public int getDate() {
        return date;
    }

    public void buyFood() {
        System.out.println("Food purchased");
    }

    void showMenu() {
        System.out.println("Showing menu for date: " + date);
    }

    @Override
    public void execute() {
        System.out.println("Canteen service is working");
    }
    @Override
    public void start() {
        System.out.println("Canteen started");
    }
    @Override
    public void stop() {
        System.out.println("Canteen stopped");
    }

    @Override
    public String toString() {
        return "Menu date=" + date;
    }
}