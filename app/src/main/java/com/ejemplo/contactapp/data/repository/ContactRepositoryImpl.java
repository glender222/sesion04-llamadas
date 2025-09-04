package com.ejemplo.contactapp.data.repository;

import com.ejemplo.contactapp.domain.model.Contact;
import com.ejemplo.contactapp.domain.repository.ContactRepository;


import java.util.ArrayList;

import java.util.UUID;


import java.util.List;

public class ContactRepositoryImpl implements ContactRepository {
    private static ContactRepositoryImpl instance;
    private final List<Contact> contacts = new ArrayList<>();

    private ContactRepositoryImpl() {}

    public static synchronized ContactRepositoryImpl getInstance() {
        if (instance == null) {
            instance = new ContactRepositoryImpl();
        }
        return instance;
    }

    @Override
    public void addContact(Contact contact) {
        Contact newContact = new Contact(UUID.randomUUID().toString(), contact.getName(), contact.getPhone());
        contacts.add(newContact);
    }

    @Override
    public void updateContact(Contact contact) {
        for (Contact c : contacts) {
            if (c.getId().equals(contact.getId())) {
                c.setName(contact.getName());
                c.setPhone(contact.getPhone());
            }
        }
    }

    @Override
    public void deleteContact(String id) {
        contacts.removeIf(c -> c.getId().equals(id));
    }

    @Override
    public List<Contact> getContacts() {
        return new ArrayList<>(contacts);
    }
}
