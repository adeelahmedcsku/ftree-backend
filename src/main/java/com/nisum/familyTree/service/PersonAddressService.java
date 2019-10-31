package com.nisum.familyTree.service;

import com.nisum.familyTree.model.PersonAddress;
import com.nisum.familyTree.repository.PersonAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class PersonAddressService {

    @Autowired
    private PersonAddressRepository personAddressRepository;


    public PersonAddressService(PersonAddressRepository personAddressRepository) {
        this.personAddressRepository = personAddressRepository;
    }

    public List<PersonAddress> findAllPersonContacts(){
        return personAddressRepository.findAllPersonAddress();
    }
}
