public class Main{
    public static void main(String[] args){
        Member member1 = new Member("Mike", "Wheeler");
        Member member2 = new Member("Steve", "Harrington");
        Book book1 = new Book(2, "Harry Potter",1998, true);
        Book book2 = new Book(2, "Fight Club",1978, true);
        Book book3 = new Book(3,"1984",1948, true);
        Library library = new Library();
        library.addBooks(book1);
        library.addBooks(book2);
        library.issueBook(member1, book1);
        library.returnBook(member1, book1);
        library.issueBook(member2, book1);
        library.issueBook(member1, book2);
        library.issueBook(member1, book3);
    }
}