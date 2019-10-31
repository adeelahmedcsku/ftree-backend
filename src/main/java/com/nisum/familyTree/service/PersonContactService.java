package com.nisum.familyTree.service;

import com.nisum.familyTree.model.PersonContact;
import com.nisum.familyTree.repository.PersonContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("personContactService")
public class PersonContactService {
    @Autowired
    private PersonContactRepository personContactRepository;


    public PersonContactService(PersonContactRepository personContactRepository) {
        this.personContactRepository = personContactRepository;
    }

    public List<PersonContact> findPersonContactById(Long personId){
        return personContactRepository.findPersonContactById(personId);
    }

    public List<Object[]> findPersonContactByPersonId(Long personId){
        return personContactRepository.findPersonContactByPersonId(personId);
    }

    public PersonContact save(PersonContact personContact) {
        return personContactRepository.save(personContact);
    }
}