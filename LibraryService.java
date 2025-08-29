import java.sql.SQLException;
import java.util.List;

public class LibraryService {
    private final LibraryDAO dao = new LibraryDAO();

    public void addBook(Book book) {
        try {
            dao.addBook(book);
            System.out.println("✅ Book added successfully.");
        } catch (SQLException e) {
            System.out.println("❌ Error adding book: " + e.getMessage());
        }
    }

    public void deleteBook(int id) {
        try {
            dao.deleteBook(id);
            System.out.println("✅ Book deleted successfully.");
        } catch (SQLException e) {
            System.out.println("❌ Error deleting book: " + e.getMessage());
        }
    }

    public void viewBooks() {
        try {
            List<Book> books = dao.getAllBooks();
            if (books.isEmpty()) {
                System.out.println("📭 No books found.");
            } else {
                System.out.println("📚 Book List:");
                books.forEach(System.out::println);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error retrieving books: " + e.getMessage());
        }
    }
}
