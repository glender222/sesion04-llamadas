package com.ejemplo.contactapp.domain.usecase;

import com.ejemplo.contactapp.domain.repository.ContactRepository;

public class DeleteContactUseCase {
    private final ContactRepository repository;

    public DeleteContactUseCase(ContactRepository repository) {
        this.repository = repository;
    }

    public void execute(String id) {
        repository.deleteContact(id);
    }
}