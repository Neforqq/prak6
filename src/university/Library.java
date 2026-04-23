package university;

public class Library extends Service {

    private int books;

    public Library(String name, int books) {
        super(name);
        this.books = books;
    }

    public int getBooks() {
        return books;
    }

    public void giveBook() {
        if (books > 0) books--;
    }

    void returnBook() {
        books++;
    }

    public void registerVisit(Student student) {
        System.out.println(student + " visited library");
    }

    @Override
    public void execute() {
        System.out.println("Library service is working");
    }
    @Override
    public void start() {
        System.out.println("Library started");
    }
    @Override
    public void stop() {
        System.out.println("Library stopped");
    }

    @Override
    public String toString() {
        return "Library books=" + books;
    }
}