import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Loan> loans = new ArrayList<>();

    public void addBooks(Book book){
        books.add(book);
    }

    public boolean isExist(Book book){
        for (Book i : books) {
            if (i == book){
                return true;
            }
        }
        return false;
    }

    public void issueBook(Member member, Book book){
        if (!isExist(book)) {
            System.out.println("The book doesn't exist");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("The book isn't available");
            return;
        }

        Loan loan = new Loan(member, book);
        loans.add(loan);
        book.borrow();

        System.out.println(member.getName() + " borrowed " + book.getTitle());
    }

    public void returnBook(Member member, Book book) {

        for (Loan loan : loans) {
            if (loan.getBook() == book && loan.getMember() == member) {
                loans.remove(loan);
                book.notAvailable();
                System.out.println(member.getName() + " returned " + book.getTitle());
                return;
            }
        }

        System.out.println("This member didn't borrow this book");
    }
}
