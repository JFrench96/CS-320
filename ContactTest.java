import static org.junit.Assert.*;

import org.junit.Test;


public class ContactTest {


    @Test
    public void testValidContactCreation() {

        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "123 Main Street");


        assertEquals(
                "C001",
                contact.getContactId());


        assertEquals(
                "John",
                contact.getFirstName());


        assertEquals(
                "Smith",
                contact.getLastName());


        assertEquals(
                "1234567890",
                contact.getPhone());


        assertEquals(
                "123 Main Street",
                contact.getAddress());
    }



    @Test
    public void testContactIdCannotBeNull() {

        try {

            new Contact(
                    null,
                    "John",
                    "Smith",
                    "1234567890",
                    "Address");


            fail("Null contact ID should fail");

        } catch (IllegalArgumentException e) {

            assertTrue(true);
        }
    }



    @Test
    public void testContactIdTooLong() {

        try {

            new Contact(
                    "12345678901",
                    "John",
                    "Smith",
                    "1234567890",
                    "Address");


            fail("Contact ID longer than 10 characters should fail");

        } catch (IllegalArgumentException e) {

            assertTrue(true);
        }
    }



    @Test
    public void testFirstNameCannotBeNull() {

        try {

            new Contact(
                    "C001",
                    null,
                    "Smith",
                    "1234567890",
                    "Address");


            fail("Null first name should fail");

        } catch (IllegalArgumentException e) {

            assertTrue(true);
        }
    }



    @Test
    public void testFirstNameTooLong() {

        try {

            new Contact(
                    "C001",
                    "ThisNameIsTooLong",
                    "Smith",
                    "1234567890",
                    "Address");


            fail("Long first name should fail");

        } catch (IllegalArgumentException e) {

            assertTrue(true);
        }
    }



    @Test
    public void testLastNameCannotBeNull() {

        try {

            new Contact(
                    "C001",
                    "John",
                    null,
                    "1234567890",
                    "Address");


            fail("Null last name should fail");

        } catch (IllegalArgumentException e) {

            assertTrue(true);
        }
    }



    @Test
    public void testLastNameTooLong() {

        try {

            new Contact(
                    "C001",
                    "John",
                    "ThisLastNameIsTooLong",
                    "1234567890",
                    "Address");


            fail("Long last name should fail");

        } catch (IllegalArgumentException e) {

            assertTrue(true);
        }
    }



    @Test
    public void testPhoneCannotBeNull() {

        try {

            new Contact(
                    "C001",
                    "John",
                    "Smith",
                    null,
                    "Address");


            fail("Null phone should fail");

        } catch (IllegalArgumentException e) {

            assertTrue(true);
        }
    }



    @Test
    public void testPhoneMustBe10Digits() {

        try {

            new Contact(
                    "C001",
                    "John",
                    "Smith",
                    "12345",
                    "Address");


            fail("Invalid phone should fail");

        } catch (IllegalArgumentException e) {

            assertTrue(true);
        }
    }



    @Test
    public void testAddressCannotBeNull() {

        try {

            new Contact(
                    "C001",
                    "John",
                    "Smith",
                    "1234567890",
                    null);


            fail("Null address should fail");

        } catch (IllegalArgumentException e) {

            assertTrue(true);
        }
    }



    @Test
    public void testAddressTooLong() {

        try {

            new Contact(
                    "C001",
                    "John",
                    "Smith",
                    "1234567890",
                    "This address is longer than thirty characters and fails");


            fail("Long address should fail");

        } catch (IllegalArgumentException e) {

            assertTrue(true);
        }
    }



    @Test
    public void testUpdateFirstName() {

        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "Address");


        contact.setFirstName("Mike");


        assertEquals(
                "Mike",
                contact.getFirstName());
    }



    @Test
    public void testUpdateLastName() {

        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "Address");


        contact.setLastName("Jones");


        assertEquals(
                "Jones",
                contact.getLastName());
    }



    @Test
    public void testUpdatePhone() {

        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "Address");


        contact.setPhone("0987654321");


        assertEquals(
                "0987654321",
                contact.getPhone());
    }



    @Test
    public void testUpdateAddress() {

        Contact contact =
                new Contact(
                        "C001",
                        "John",
                        "Smith",
                        "1234567890",
                        "Old Address");


        contact.setAddress("New Address");


        assertEquals(
                "New Address",
                contact.getAddress());
    }
}
