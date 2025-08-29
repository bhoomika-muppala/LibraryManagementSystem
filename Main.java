import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final LibraryService service = new LibraryService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n📖 Library Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. View All Books");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> deleteBook();
                case 3 -> service.viewBooks();
                case 4 -> {
                    System.out.println("👋 Exiting...");
                    return;
                }
                default -> System.out.println("❗ Invalid choice.");
            }
        }
    }

    private static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();  // Consume newline

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Name: ");  // Updated prompt
        String name = sc.nextLine();

        Book book = new Book(id, title, name);
        service.addBook(book);
    }

    private static void deleteBook() {
        System.out.print("Enter Book ID to delete: ");
        int id = sc.nextInt();
        service.deleteBook(id);
    }
}
