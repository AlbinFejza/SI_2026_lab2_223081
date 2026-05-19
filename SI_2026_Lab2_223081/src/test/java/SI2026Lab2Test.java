import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SI2026Lab2Test {

    // --- Task 5: Every Statement Coverage for searchBookByTitle ---
    @Test
    public void searchBookEveryStatementTest() {
        Library library = new Library();

        // TC1: Triggers early IllegalArgumentException statement
        assertThrows(IllegalArgumentException.class, () -> {
            library.searchBookByTitle("");
        });

        // TC2: Executes match statement, loop, and normal return list statements
        Book book = new Book("Clean Code", "Robert C. Martin", "Programming");
        library.addBook(book);
        List<Book> found = library.searchBookByTitle("Clean Code");
        assertNotNull(found);
        assertEquals(1, found.size());

        // TC3: Executes the empty check statement and returns null
        List<Book> notFound = library.searchBookByTitle("Nonexistent Book");
        assertNull(notFound);
    }

    // --- Task 7: Every Branch Coverage for borrowBook ---
    @Test
    public void borrowBookEveryBranchTest() {
        Library library = new Library();

        // TC1: True branch of initial validation check
        assertThrows(IllegalArgumentException.class, () -> {
            library.borrowBook("", "Author");
        });

        // TC2: False branch of loop element match -> hits "Book not found" exception branch
        assertThrows(RuntimeException.class, () -> {
            library.borrowBook("Clean Code", "Robert C. Martin");
        });

        Book book = new Book("Clean Code", "Robert C. Martin", "Programming");
        library.addBook(book);

        // TC3: Match found, book not borrowed branch -> Sets true and returns safely
        library.borrowBook("Clean Code", "Robert C. Martin");
        assertTrue(book.isBorrowed());

        // TC4: Match found, but book IS already borrowed branch -> Throws already borrowed exception
        assertThrows(RuntimeException.class, () -> {
            library.borrowBook("Clean Code", "Robert C. Martin");
        });
    }

    // --- Task 9: Multiple Condition Coverage ---
    @Test
    public void borrowBookMultipleConditionTest() {
        Library library = new Library();

        // Condition evaluation: if (title.isEmpty() || author.isEmpty())
        // Case 1: True || X (Short-circuit)
        assertThrows(IllegalArgumentException.class, () -> library.borrowBook("", "Author"));

        // Case 2: False || True
        assertThrows(IllegalArgumentException.class, () -> library.borrowBook("Title", ""));

        // Case 3: False || False -> enters execution loop
        assertThrows(RuntimeException.class, () -> library.borrowBook("Title", "Author"));
    }

    @Test
    public void searchBookMultipleConditionTest() {
        Library library = new Library();
        Book book = new Book("1984", "George Orwell", "Dystopian");
        library.addBook(book);

        // Condition evaluation: if (book.getTitle().equalsIgnoreCase(title) && !book.isBorrowed())
        // Case 1: False && X (Short-circuit)
        assertNull(library.searchBookByTitle("Wrong Title"));

        // Case 2: True && False
        book.setBorrowed(true);
        assertNull(library.searchBookByTitle("1984"));

        // Case 3: True && True
        book.setBorrowed(false);
        List<Book> results = library.searchBookByTitle("1984");
        assertNotNull(results);
        assertEquals(1, results.size());
    }
}