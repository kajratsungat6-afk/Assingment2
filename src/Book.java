public class Book {
    private int id;
    private String title;
    private int year;
    private boolean available;

    public Book(int id, String title, int year, boolean available){
        this.id = id;
        this.title = title;
        this.year = year;
        this.available = available;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrow(){
        available = true;
    }

    public void notAvailable(){
        available = false;
    }

    public String getTitle() {
        return title;
    }
}
