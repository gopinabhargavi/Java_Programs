package com.version4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public class ContactBook {
	HashMap<String, Contact> contactMap = new HashMap<String, Contact>();

	public void addContact(Contact contact) {
		if(contactMap.containsKey(contact.getMobile())) {
			System.out.println("Contact Already exists...");
		}else {
			if(!contact.getEmail().contains("@")) {
				System.out.println("Invalid email");
			}else if(!(contact.getMobile().length() == 10)) {
				System.out.println("Inavlid contact number : Exactly 10 digits");
			}else if(contact.getName().equals("") || contact.getName() == null ) {
				System.out.println("Invalid name");
			}else {
				contactMap.put(contact.getMobile(), contact);
				System.out.println("Contact Added Succesfully...");
			}
		}
	}
	
	public void removeContact(String mobile) {
		if(mobile.length() == 10) {
			if(contactMap.containsKey(mobile)) {
				contactMap.remove(mobile);
				System.out.println("Contact removed successfully..");
			}else {
				System.out.println("Invalid contact number.");
			}
		}else {
			System.out.println("Mobile number must be 10 digits...");
		}
				
	}
	
	public void updateNameContact(String name, String phone) {
		if(phone.length() == 10) {
			Contact contact = contactMap.get(phone);
			if(contact != null) {
			contact.setName(name);
			System.out.println("Contact updated successfully...");
		}else {
			System.out.println("No contact found...");
		}
		}else {
			System.out.println("Mobile number must be 10 digits...");
		}
	}
	
	public void updateEmailContact(String email, String phone) {
		if(email.contains("@")) {
			if(phone.length()==10) {
			Contact contact=contactMap.get(phone);
			if(contact != null) {
				contact.setEmail(email);
				System.out.println("contact updated successfully......");
			}
			else {
				System.out.println("No contact found..........");
			}
			}
			
			else {
				System.out.println("Invalid phone number:must be 10 digits....");
			}
			}
			else {
				System.out.println("Invalid email: must contain @");
			}

	}
	
	public void showContacts() {
		if(!contactMap.isEmpty()) {
			Collection<Contact> contacts=contactMap.values();
			for(Contact contact: contacts) {
				System.out.println(contact);
		}
		}
			else {
				System.out.println("No contacts saved to show......");
			}	
	}
	
	public void searchContact(String mobile) {
		if(mobile.length()==10){
			Contact contact=contactMap.get(mobile);
			if(contact != null) {
				System.out.println(contact);
			}
			else {
				System.out.println("No contact found..........");
			}
		}			
	}	
}
