import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactTest {

    // ---------- Valid contact ----------
    @Test
    void testValidContactIsCreated() {
        Contact c = new Contact("1234567890", "John", "Smith", "5551234567", "123 Main St");
        assertEquals("1234567890", c.getContactId());
        assertEquals("John", c.getFirstName());
        assertEquals("Smith", c.getLastName());
        assertEquals("5551234567", c.getPhone());
        assertEquals("123 Main St", c.getAddress());
    }

    // ---------- Contact ID ----------
    @Test
    void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "John", "Smith", "5551234567", "123 Main St"));
    }

    @Test
    void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "John", "Smith", "5551234567", "123 Main St"));
    }

    // ---------- First name ----------
    @Test
    void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Johnathanxx", "Smith", "5551234567", "123 Main St"));
    }

    @Test
    void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", null, "Smith", "5551234567", "123 Main St"));
    }

    // ---------- Last name ----------
    @Test
    void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smithsonian", "5551234567", "123 Main St"));
    }

    @Test
    void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", null, "5551234567", "123 Main St"));
    }

    // ---------- Phone ----------
    @Test
    void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith", "555123456", "123 Main St"));
    }

    @Test
    void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith", "55512345678", "123 Main St"));
    }

    @Test
    void testPhoneNotDigits() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith", "555abc4567", "123 Main St"));
    }

    @Test
    void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith", null, "123 Main St"));
    }

    // ---------- Address ----------
    @Test
    void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith", "5551234567",
                        "1234567890123456789012345678901")); // 31 chars
    }

    @Test
    void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith", "5551234567", null));
    }

    // ---------- Setters also enforce the rules ----------
    @Test
    void testSettersRejectBadValues() {
        Contact c = new Contact("1", "John", "Smith", "5551234567", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> c.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> c.setLastName("Smithsonian"));
        assertThrows(IllegalArgumentException.class, () -> c.setPhone("123"));
        assertThrows(IllegalArgumentException.class, () -> c.setAddress(null));
    }

    // ---------- ID cannot be updated ----------
    @Test
    void testContactIdNotUpdatable() {
        // Contact has no setContactId method, so the ID can't change after creation
        assertThrows(NoSuchMethodException.class,
            () -> Contact.class.getMethod("setContactId", String.class));
    }

    // ---------- Maximum-length values are accepted ----------
    @Test
    void testMaxLengthValuesAccepted() {
        Contact c = new Contact("1234567890", "ABCDEFGHIJ", "ABCDEFGHIJ",
                                "5551234567", "x".repeat(30));
        assertEquals("ABCDEFGHIJ", c.getFirstName());
        assertEquals("ABCDEFGHIJ", c.getLastName());
        assertEquals(30, c.getAddress().length());
    }
}
