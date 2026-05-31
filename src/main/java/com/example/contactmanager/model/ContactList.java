package com.example.contactmanager.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class ContactList {
    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @JsonIgnoreProperties({"contacts"})
    @OneToMany(mappedBy = "contactList", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Contact> contacts;

    public ContactList() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }


}
