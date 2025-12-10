import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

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

}
