public class Book {
    private int id;
    private String title;
    private String name; 

    public Book(int id, String title, String name) {
        this.id = id;
        this.title = title;
        this.name = name;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return id + " | " + title + " | " + name;
    }
}
