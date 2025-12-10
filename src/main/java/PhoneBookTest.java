import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

public class PhoneBookTest {
    @Test
    public void addShouldReturnContactsCount() {
        PhoneBook book = new PhoneBook();

        int count1 = book.add("Семен", "+7 (921) 142-27-64");
        int count2 = book.add("Артем", "+7 (911) 141-72-40");

        assertEquals(1, count1);
        assertEquals(2, count2);
    }

    @Test
    public void findByNumberShouldReturnName() {
        PhoneBook book = new PhoneBook();
        book.add("Alice", "111");
        book.add("Bob", "222");

        assertEquals("Alice", book.findByNumber("111"));
        assertEquals("Bob", book.findByNumber("222"));
        assertNull(book.findByNumber("333"));
    }

    @Test
    public void findByNameShouldReturnNumber() {
        PhoneBook book = new PhoneBook();
        book.add("Alice", "111");

        assertEquals("111", book.findByName("Alice"));
        assertNull(book.findByName("Bob"));
    }

    @Test
    public void printAllNamesShouldPrintSorted() {
        PhoneBook book = new PhoneBook();
        book.add("Charlie", "333");
        book.add("Alice", "111");
        book.add("Bob", "222");

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(out));

        try {
            book.printAllNames();
        } finally {
            System.setOut(originalOut);
        }

        String result = out.toString().trim();
        String[] lines = result.split("\\R"); // разделяем по переводу строки

        assertArrayEquals(new String[]{"Alice", "Bob", "Charlie"}, lines);
    }

}
