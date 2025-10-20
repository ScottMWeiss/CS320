//CS 320 - ContactServiceTest.java
//Scott Weiss
//2025-09-21

package ContactTest;

import Contact.ContactService;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.Assert.*;
import org.junit.jupiter.api.AfterEach;

class ContactServiceTest {

	@AfterEach
	public void setup() {
		ContactService.contact.clear();
	}
	
	@Test
	@DisplayName("Contact addition")
	void contactAddition() {
		String iD = "1";
		String firstName = "Scott";
		String lastName = "Weiss";
		String number = "1234567890";
		String address = "111 Main Ave";
		
		ContactService temporaryContact = new ContactService();
		assertEquals(0,  ContactService.contact.size());
		temporaryContact.contactAdd(firstName, lastName, number, address);
		assertTrue(ContactService.contact.containsKey(iD));
		assertEquals(firstName, ContactService.contact.get(iD).getFirstName());
		assertEquals(lastName, ContactService.contact.get(iD).getLastName());
		assertEquals(number, ContactService.contact.get(iD).getNumber());
		assertEquals(address, ContactService.contact.get(iD).getAddress());
	}
	
	@Test
	@DisplayName("Updating the contact if ID is valid.")
	void contactUpdate() {
		String iD = "1";
		String firstName = "Scott";
		String lastName = "Weiss";
		String number = "1234567890";
		String address = "111 Main Ave";
		
		ContactService temporaryContact = new ContactService();
		temporaryContact.contactAdd(firstName, lastName, number, address);
		temporaryContact.contactUpdating("1",  firstName, lastName, number,  "Updated address.");
		assertEquals("Updated address.", ContactService.contact.get(iD).getAddress());
		assertEquals(firstName, ContactService.contact.get(iD).getFirstName());
		assertEquals(lastName, ContactService.contact.get(iD).getLastName());
		assertEquals(number, ContactService.contact.get(iD).getNumber());
	}
	
	@Test
	@DisplayName("Testing contact deletion.")
	void contactDeletion() {
		//String iD = "1";
		String firstName = "Scott";
		String lastName = "Weiss";
		String number = "1234567890";
		String address = "111 Main Ave";
		
		ContactService temporaryContact = new ContactService();
		assertEquals(0, ContactService.contact.size());
		temporaryContact.contactAdd(firstName, lastName, number, address);
		assertEquals(1, ContactService.contact.size());
		temporaryContact.contactDelete("1");
	}
	
	@Test
	@DisplayName("Updating the contact if ID is not valid.")
	void contactUpdateInvalidID() {
		String iD = "1";
		String firstName = "Scott";
		String lastName = "Weiss";
		String number = "1234567890";
		String address = "111 Main Ave";
		
		ContactService temporaryContact = new ContactService();
		temporaryContact.contactAdd(firstName, lastName, number, address);
		temporaryContact.contactUpdating("1",  firstName, lastName, number,  "Updated address.");
		assertNotEquals("Updated address.", ContactService.contact.get(iD).getAddress());
		assertEquals(firstName, ContactService.contact.get(iD).getFirstName());
		assertEquals(lastName, ContactService.contact.get(iD).getLastName());
		assertEquals(number, ContactService.contact.get(iD).getNumber());
	}
}
