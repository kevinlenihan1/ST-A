package Contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;

    @BeforeEach
    public void setup() {
        service = new ContactService();
    }

    @Test
    public void testAddContact() {
        Contact contact = new Contact("001", "Alice", "Smith", "1112223333", "1 Road Ave");
        service.addContact(contact);
        // No exception thrown = success
    }

    @Test
    public void testDeleteContact() {
        Contact contact = new Contact("002", "Bob", "Jones", "2223334444", "2 Street Rd");
        service.addContact(contact);
        service.deleteContact("002");
    }

    @Test
    public void testUpdatePhone() {
        Contact contact = new Contact("003", "Eve", "Adams", "3334445555", "3 Lane Blvd");
        service.addContact(contact);
        service.updatePhone("003", "9998887777");
        assertEquals("9998887777", contact.getPhone());
    }

    @Test
    public void testUpdateNonExistentContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("999", "Ghost");
        });
    }
}
