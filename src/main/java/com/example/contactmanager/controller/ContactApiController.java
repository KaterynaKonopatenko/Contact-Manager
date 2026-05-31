package com.example.contactmanager.controller;


import com.example.contactmanager.model.ContactList;
import com.example.contactmanager.model.Contact;
import com.example.contactmanager.service.ContactService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ContactApiController {

    private final ContactService service;

    public ContactApiController(ContactService service) {
        this.service = service;
    }

    @GetMapping("/lists")
    public List<ContactList> getAllLists() {
        return service.getAllLists();
    }

    @PostMapping("/lists")
    public ContactList createList(@RequestBody ContactList list) {
        return service.createList(list);
    }

    @DeleteMapping("/lists/{id}")
    public ResponseEntity<Void> deleteList(@PathVariable Long id) {
        service.deleteListById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/lists/{listId}/contacts")
    public List<Contact> getContacts(@PathVariable Long listId) {
        return service.getContactsByListId(listId);
    }

    @PostMapping("/lists/{listsId}/contacts")
    public Contact addContact(@PathVariable Long listsId, @RequestBody Contact contact) {
        return service.addContact(listsId, contact);
    }

    @PutMapping("/contacts/{id}")
    public Contact updateContact(@PathVariable Long id, @RequestBody Contact contact) {
        return service.updateContact(id, contact);
    }

    @DeleteMapping("/contacts/{id}")
    public ResponseEntity<Void> deleteContact(@PathVariable Long id) {
        service.deleteContactById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/contacts/search")
    public List<Contact> search(@RequestParam String name) {
        return service.searchByName(name);
    }
}
