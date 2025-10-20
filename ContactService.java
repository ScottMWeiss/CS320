//CS 320 - ContactService.java
//Scott Weiss
//2025-09-21

package Contact;

import java.util.HashMap;


public class ContactService {
	
	int iD = 0;
	public static HashMap<String, Contact> contact = new HashMap<String, Contact>();
	
	public void contactAdd(String firstName, String lastName, String number, String address) {
		String tempID = Integer.toString(iD);
		Contact temporaryContact = new Contact (tempID, firstName, lastName, number, address);
		contact.put(tempID,  temporaryContact);
		
		iD += 1;
	}
	
	public void contactDelete(String ID) {
		if (contact.containsKey(ID)){
			contact.remove(ID);
		}
	}
	
	public void contactUpdating(String ID, String newFirstName, String newLastName, String newNumber, String newAddress) {
		if (contact.containsKey(ID)) {
			contact.get(ID).setFirstName(newFirstName);
			contact.get(ID).setLastName(newLastName);
			contact.get(ID).setNumber(newNumber);
			contact.get(ID).setAddress(newAddress);
		}
	}
	
}