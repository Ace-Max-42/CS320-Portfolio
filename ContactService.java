import java.util.HashMap;
import java.util.Map;

public class ContactService {

    // In-memory storage: contact ID -> Contact (no database needed)
    private final Map<String, Contact> contacts = new HashMap<>();

    // ---------- Add ----------
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
        contacts.put(contact.getContactId(), contact);
    }

    // ---------- Delete ----------
    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact not found");
        }
        contacts.remove(contactId);
    }

    // ---------- Update (firstName, lastName, phone, address) ----------
    public void updateFirstName(String contactId, String firstName) {
        getExistingContact(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        getExistingContact(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        getExistingContact(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        getExistingContact(contactId).setAddress(address);
    }

    // ---------- Lookup ----------
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    // Helper: finds a contact or throws if it doesn't exist
    private Contact getExistingContact(String contactId) {
        Contact c = contacts.get(contactId);
        if (c == null) {
            throw new IllegalArgumentException("Contact not found");
        }
        return c;
    }
}