package com.example.contactmanager.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.contactmanager.model.ContactList;

public interface ContactListRepository extends JpaRepository<ContactList, Long> {
}
