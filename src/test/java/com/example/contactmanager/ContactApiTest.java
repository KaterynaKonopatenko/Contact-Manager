package com.example.contactmanager;

import com.example.contactmanager.model.Contact;
import com.example.contactmanager.model.ContactList;
import com.example.contactmanager.repo.ContactListRepository;
import com.example.contactmanager.repo.ContactRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ContactApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ContactListRepository listRepo;

    @Autowired
    private ContactRepository contactRepo;

    @BeforeEach
    void setUp() {
        listRepo.deleteAll();
        contactRepo.deleteAll();
    }

    @Test
    void testGetAllListsEmpty() throws Exception {
        mockMvc.perform(get("/api/lists"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testCreateListApi() throws Exception {
        ContactList list = new ContactList();
        list.setName("Test");
        mockMvc.perform(post("/api/lists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(list)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(list.getName()));
    }

    @Test
    void testDeleteListApi() throws Exception {
        ContactList list = new ContactList();
        list.setName("Delete");
        ContactList savedList = listRepo.save(list);

        mockMvc.perform(delete("/api/lists/" + savedList.getId()))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/lists"))
                .andExpect(content().json("[]"));
    }

    @Test
    void testAddContactApi() throws Exception {
        ContactList list = new ContactList();
        list.setName("ContactList");
        ContactList savedList = listRepo.save(list);

        Contact contact = new Contact();
        contact.setName("Contact");
        contact.setPhone("123456789");
        contact.setEmail("contact@test.com");

        mockMvc.perform(post("/api/lists/" + savedList.getId() + "/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(contact)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(contact.getName()));
    }

    @Test
    void testGetContactsByListApi() throws Exception {
        ContactList list = new ContactList();
        list.setName("List");
        ContactList savedList = listRepo.save(list);

        Contact contact = new Contact();
        contact.setName("TestList");
        contact.setPhone("2345678");
        contact.setEmail("testlist@test.com");
        contact.setContactList(savedList);
        contactRepo.save(contact);

        mockMvc.perform(get("/api/lists/" + savedList.getId() + "/contacts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value(contact.getName()));
    }

    @Test
    void testDeleteContactApi() throws Exception {
        ContactList list = new ContactList();
        list.setName("List");
        ContactList savedList = listRepo.save(list);

        Contact contact = new Contact();
        contact.setName("ToDelete");
        contact.setPhone("8765432345");
        contact.setName("todelete@test.com");
        contact.setContactList(savedList);
        Contact savedContact = contactRepo.save(contact);

        mockMvc.perform(delete("/api/contacts/" + savedContact.getId()))
                .andExpect(status().isOk());
    }

    @Test
    void testUpdateContactApi() throws Exception {
        ContactList list = new ContactList();
        list.setName("List");
        ContactList savedList = listRepo.save(list);

        Contact contact = new Contact();
        contact.setName("Old");
        contact.setPhone("2345675432");
        contact.setEmail("old@test.com");
        contact.setContactList(savedList);
        Contact savedContact = contactRepo.save(contact);

        Contact updatedContact = new Contact();
        updatedContact.setName("New");
        updatedContact.setPhone("8765432345");
        updatedContact.setEmail("new@test.com");

        mockMvc.perform(put("/api/contacts/" + savedContact.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedContact)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(updatedContact.getName()));
    }

    @Test
    void testSearchContactApi() throws Exception {
        ContactList list = new ContactList();
        list.setName("List");
        ContactList savedList = listRepo.save(list);

        Contact contact = new Contact();
        contact.setName("Search");
        contact.setPhone("245676543");
        contact.setEmail("search@test.com");
        contact.setContactList(savedList);
        contactRepo.save(contact);

        mockMvc.perform(get("/api/contacts/search?name=search"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value(contact.getName()));
    }

    @Test
    void testSearchContactsNotFound() throws Exception {
        mockMvc.perform(get("/api/contacts/search?name=notfound"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testGetAllListsNotEmpty() throws Exception {
        ContactList list = new ContactList();
        list.setName("List");
        listRepo.save(list);

        mockMvc.perform(get("/api/lists"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value(list.getName()));
    }
}
