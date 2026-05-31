package com.example.contactmanager;

import com.example.contactmanager.model.Contact;
import com.example.contactmanager.model.ContactList;
import com.example.contactmanager.repo.ContactListRepository;
import com.example.contactmanager.repo.ContactRepository;
import com.example.contactmanager.service.ContactService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ContactServiceTest {

    @Autowired
    private ContactService service;

    @Autowired
    private ContactListRepository listRepo;

    @Autowired
    private ContactRepository contactRepo;

    @BeforeEach
    void setUp() {
        contactRepo.deleteAll();
        listRepo.deleteAll();
    }

    @Test
    void testCreateList(){
        ContactList list = new ContactList();
        list.setName("Test List");
        ContactList savedList = service.createList(list);
        assertNotNull(savedList.getId());
        assertEquals("Test List",savedList.getName());
    }

    @Test
    void testGetAllList(){
        ContactList list = new ContactList();
        list.setName("Work");
        service.createList(list);
        List<ContactList> lists = service.getAllLists();
        assertFalse(lists.isEmpty());
    }

    @Test
    void testDeleteList(){
        ContactList list = new ContactList();
        list.setName("ToDelete");
        ContactList savedList = service.createList(list);
        service.deleteListById(savedList.getId());
        assertTrue(service.getListById(savedList.getId()).isEmpty());
    }

    @Test
    void testAddContact(){
        ContactList list = new ContactList();
        list.setName("ToAdd");
        ContactList savedList = service.createList(list);

        Contact contact = new Contact();
        contact.setName("ToAdd");
        contact.setPhone("1738945");
        contact.setEmail("toadd@test.com");

        Contact savedContact = service.addContact(savedList.getId(), contact);
        assertNotNull(savedContact.getId());
        assertEquals("ToAdd",savedContact.getName());
    }

    @Test
    void testGetContactByList(){
        ContactList list = new ContactList();
        list.setName("TestList");
        ContactList savedList = service.createList(list);

        Contact contact = new Contact();
        contact.setName("TestList");
        contact.setPhone("34567874");
        contact.setEmail("testlist@test.com");
        service.addContact(savedList.getId(), contact);

        List<Contact> contacts = service.getContactsByListId(savedList.getId());
        assertEquals(1, contacts.size());
    }

    @Test
    void testDeleteContact(){
        ContactList list = new ContactList();
        list.setName("List");
        ContactList savedList = service.createList(list);

        Contact contact = new Contact();
        contact.setName("List");
        contact.setPhone("23456789");
        contact.setEmail("list@test.com");
        Contact savedContact = service.addContact(savedList.getId(), contact);

        service.deleteContactById(savedContact.getId());
        assertTrue(service.getContactById(savedContact.getId()).isEmpty());
    }

    @Test
    void testUpdateContact(){
        ContactList list = new ContactList();
        list.setName("List1");
        ContactList savedList = service.createList(list);

        Contact contact = new Contact();
        contact.setName("OldList");
        contact.setPhone("2345678909");
        contact.setEmail("oldlist@test.com");
        Contact savedContact = service.addContact(savedList.getId(), contact);

        Contact updatedContact = new Contact();
        updatedContact.setName("NewList");
        updatedContact.setPhone("234567345678");
        updatedContact.setEmail("newlist@test.com");
        Contact updatedSavedContact = service.addContact(savedList.getId(), updatedContact);

        assertEquals("NewList", updatedSavedContact.getName());
        assertEquals("234567345678", updatedSavedContact.getPhone());
    }

    @Test
    void testSearchByName(){
        ContactList list = new ContactList();
        list.setName("SearchList");
        ContactList savedList = service.createList(list);

        Contact contact = new Contact();
        contact.setName("SearchList");
        contact.setPhone("23456789");
        contact.setEmail("searchlist@test.com");
        service.addContact(savedList.getId(), contact);

        List<Contact> res = service.searchByName("search");
        assertFalse(res.isEmpty());
        assertEquals("SearchList", res.get(0).getName());
    }

    @Test
    void testSearchByNameNotFound(){
        List<Contact> res = service.searchByName("SearchList");
        assertTrue(res.isEmpty());
    }

    @Test
    void testGetListById(){
        ContactList list = new ContactList();
        list.setName("TestFind");
        ContactList savedList = service.createList(list);

        var found = service.getListById(savedList.getId());
        assertTrue(found.isPresent());
        assertEquals("TestFind", found.get().getName());
    }
}
