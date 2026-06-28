import static org.junit.Assert.*;

import org.junit.Test;


public class ContactServiceTest {


    @Test
    public void testAddContact() {

        ContactService service =
                new ContactService();


        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "Address");


        service.addContact(contact);


        assertEquals(
                contact,
                service.getContact("C001"));
    }



    @Test
    public void testAddDuplicateContact() {

        ContactService service =
                new ContactService();


        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "Address");


        service.addContact(contact);


        try {

            service.addContact(contact);

            fail("Duplicate contact should fail");

        } catch (IllegalArgumentException e) {

            assertEquals(
                    "Contact ID already exists",
                    e.getMessage());
        }
    }



    @Test
    public void testAddNullContact() {

        ContactService service =
                new ContactService();


        try {

            service.addContact(null);

            fail("Null contact should fail");

        } catch (IllegalArgumentException e) {

            assertEquals(
                    "Contact cannot be null",
                    e.getMessage());
        }
    }



    @Test
    public void testDeleteContact() {

        ContactService service =
                new ContactService();


        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "Address");


        service.addContact(contact);


        service.deleteContact("C001");


        assertNull(
                service.getContact("C001"));
    }



    @Test
    public void testUpdateFirstName() {

        ContactService service =
                new ContactService();


        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "Address");


        service.addContact(contact);


        service.updateFirstName(
                "C001",
                "Mike");


        assertEquals(
                "Mike",
                service.getContact("C001").getFirstName());
    }



    @Test
    public void testUpdateLastName() {

        ContactService service =
                new ContactService();


        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "Address");


        service.addContact(contact);


        service.updateLastName(
                "C001",
                "Jones");


        assertEquals(
                "Jones",
                service.getContact("C001").getLastName());
    }



    @Test
    public void testUpdatePhone() {

        ContactService service =
                new ContactService();


        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "Address");


        service.addContact(contact);


        service.updatePhone(
                "C001",
                "0987654321");


        assertEquals(
                "0987654321",
                service.getContact("C001").getPhone());
    }



    @Test
    public void testUpdateAddress() {

        ContactService service =
                new ContactService();


        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "Address");


        service.addContact(contact);


        service.updateAddress(
                "C001",
                "New Address");


        assertEquals(
                "New Address",
                service.getContact("C001").getAddress());
    }
}