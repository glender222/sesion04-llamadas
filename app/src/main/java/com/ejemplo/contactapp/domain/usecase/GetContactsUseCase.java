package com.ejemplo.contactapp.domain.usecase;

import com.ejemplo.contactapp.domain.model.Contact;
import com.ejemplo.contactapp.domain.repository.ContactRepository;
import java.util.List;

public class GetContactsUseCase {
    private final ContactRepository repository;

    public GetContactsUseCase(ContactRepository repository) {
        this.repository = repository;
    }

    public List<Contact> execute() {
        return repository.getContacts();
    }
}