package com.ejemplo.contactapp.domain.usecase;

import com.ejemplo.contactapp.domain.model.Contact;
import com.ejemplo.contactapp.domain.repository.ContactRepository;

public class AddContactUseCase {
    private final ContactRepository repository;

    public AddContactUseCase(ContactRepository repository) {
        this.repository = repository;
    }

    public void execute(Contact contact) {
        repository.addContact(contact);
    }
}