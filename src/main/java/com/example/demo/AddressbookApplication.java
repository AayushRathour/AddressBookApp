package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.service.AddressBook;

@SpringBootApplication
public class AddressbookApplication {

	public static void main(String[] args) {
		SpringApplication.run(AddressbookApplication.class, args);
		System.out.println("Welcome to Address Book Program ");
		
		AddressBook adressBook = new AddressBook();
		
		adressBook.addContact();
		adressBook.editContact();
		
		
	}

}
