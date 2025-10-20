//CS 320 - ContactTest.java
//Scott Weiss
//2025-09-21

package ContactTest;


import Contact.Contact;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.Assert.*;

class ContactTest {
	
	@Test
	void testContact() {
		Contact contact = new Contact("1", "Scott", "Weiss", "1234567890", "111 Main Ave");
		assertTrue(contact.getContactId().equals("1"));
		assertTrue(contact.getFirstName().equals("Scott"));
		assertTrue(contact.getLastName().equals("Weiss"));
		assertTrue(contact.getNumber().equals("1234567890"));
		assertTrue(contact.getAddress().equals("111 Main Ave"));
	}

	@DisplayName("Testing contactId")
	@Test
	void contactIdTest() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345678901", "Scott", "Weiss", "1234567890", "111 Main Ave");
		});
	}

	@DisplayName("Testing firstName")
	@Test
	void firstNameTest() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1", "12345678901", "Weiss", "1234567890", "111 Main Ave");
		});
	}
	
	@DisplayName("Testing lastName")
	@Test
	void lastNameTest() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1", "Scott", "12345678901", "1234567890", "111 Main Ave");
		});
	}
	
	@DisplayName("Testing number")
	@Test
	void numberTest() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1", "Scott", "Weiss", "12345678901", "111 Main Ave");
		});
	}
	
	@DisplayName("Testing address")
	@Test
	void descriptionTest() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1", "Scott", "Weiss", "1234567890", "1234567890123456789012345678901");
		});
	}
	
	
}
