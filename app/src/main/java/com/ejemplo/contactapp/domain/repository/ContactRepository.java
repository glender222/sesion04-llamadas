package com.ejemplo.contactapp.domain.repository;

import com.ejemplo.contactapp.domain.model.Contact;
import java.util.List;
public interface ContactRepository {

    void addContact(Contact contact);
    void updateContact(Contact contact);
    void deleteContact(String id);
    List<Contact> getContacts();

}
