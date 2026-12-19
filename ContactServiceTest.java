import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

    private ContactService service;

    // Runs before EACH test so every test starts with a fresh service
    @BeforeEach
    void setUp() {
        service = new ContactService();
    }

    private Contact sampleContact(String id) {
        return new Contact(id, "John", "Smith", "5551234567", "123 Main St");
    }

    // ---------- Add ----------
    @Test
    void testAddContact() {
        service.addContact(sampleContact("1"));
        assertNotNull(service.getContact("1"));
    }

    @Test
    void testAddDuplicateIdFails() {
        service.addContact(sampleContact("1"));
        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(sampleContact("1")));
    }

    @Test
    void testAddNullContactFails() {
        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(null));
    }

    // ---------- Delete ----------
    @Test
    void testDeleteContact() {
        service.addContact(sampleContact("1"));
        service.deleteContact("1");
        assertNull(service.getContact("1"));
    }

    @Test
    void testDeleteMissingContactFails() {
        assertThrows(IllegalArgumentException.class, () ->
            service.deleteContact("999"));
    }

    // ---------- Update ----------
    @Test
    void testUpdateFirstName() {
        service.addContact(sampleContact("1"));
        service.updateFirstName("1", "Jane");
        assertEquals("Jane", service.getContact("1").getFirstName());
    }

    @Test
    void testUpdateLastName() {
        service.addContact(sampleContact("1"));
        service.updateLastName("1", "Doe");
        assertEquals("Doe", service.getContact("1").getLastName());
    }

    @Test
    void testUpdatePhone() {
        service.addContact(sampleContact("1"));
        service.updatePhone("1", "9998887777");
        assertEquals("9998887777", service.getContact("1").getPhone());
    }

    @Test
    void testUpdateAddress() {
        service.addContact(sampleContact("1"));
        service.updateAddress("1", "456 Oak Ave");
        assertEquals("456 Oak Ave", service.getContact("1").getAddress());
    }

    @Test
    void testUpdateMissingContactFails() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("999", "Jane"));
    }

    @Test
    void testUpdateWithInvalidValueFails() {
        service.addContact(sampleContact("1"));
        assertThrows(IllegalArgumentException.class, () ->
            service.updatePhone("1", "123"));
    }
}