package com.example.contactmanager.service;

import com.example.contactmanager.model.Contact;
import com.example.contactmanager.model.ContactList;
import com.example.contactmanager.repo.ContactListRepository;
import com.example.contactmanager.repo.ContactRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ContactService {

    private final ContactListRepository listRepo;
    private final ContactRepository contactRepo;

    public ContactService(ContactListRepository listRepo, ContactRepository contactRepo) {
        this.listRepo = listRepo;
        this.contactRepo = contactRepo;
    }

    public List<ContactList> getAllLists() {
        return listRepo.findAll();
    }

    public Optional<ContactList> getListById(Long id) {
        return listRepo.findById(id);
    }

    public ContactList createList(ContactList list) {
        return listRepo.save(list);
    }

    public void deleteListById(Long id) {
        listRepo.deleteById(id);
    }

    public List<Contact> getContactsByListId(Long listId) {
        return contactRepo.findByContactListId(listId);
    }

    public Optional<Contact> getContactById(Long id) {
        return contactRepo.findById(id);
    }

    @Transactional
    public Contact addContact(Long listId, Contact contact) {
        ContactList list = listRepo.findById(listId).orElseThrow();
        contact.setContactList(list);
        return contactRepo.save(contact);
    }

    public Contact updateContact(Long id, Contact updated) {
        Contact contact = contactRepo.findById(id).orElseThrow();
        contact.setName(updated.getName());
        contact.setPhone(updated.getPhone());
        contact.setEmail(updated.getEmail());
        return contactRepo.save(contact);
    }

    public void deleteContactById(Long id) {
        contactRepo.deleteById(id);
    }

    public List<Contact> searchByName(String name) {
        return contactRepo.findByNameContainingIgnoreCase(name);
    }
}
