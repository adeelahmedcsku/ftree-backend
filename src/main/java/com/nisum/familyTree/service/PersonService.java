package com.nisum.familyTree.service;

import com.nisum.familyTree.model.Person;
import com.nisum.familyTree.model.PersonAddress;
import com.nisum.familyTree.model.PersonBiographical;
import com.nisum.familyTree.model.PersonContact;
import com.nisum.familyTree.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Service("personService")
public class PersonService {

    private PersonRepository personRepository;
    private PersonAddressRepository personAddressRepository;
    private PersonBiographicalRepository personBiographicalRepository;
    private PersonContactRepository personContactRepository;
    private PersonRelationRepository personRelationRepository;
    private UserActivityLogRepository userActivityLogRepository;
    private UserChangeRequestRepository familyTreeActivityRequestRepository;
    @PersistenceContext
    private EntityManager em;

    @Autowired
    public PersonService(PersonRepository personRepository, PersonAddressRepository personAddressRepository,
                         PersonBiographicalRepository personBiographicalRepository,
                         PersonContactRepository personContactRepository,
                         PersonRelationRepository personRelationRepository,
                         UserActivityLogRepository userActivityLogRepository,
                         UserChangeRequestRepository familyTreeActivityRequestRepository) {

        this.personRepository = personRepository;
        this.personAddressRepository = personAddressRepository;
        this.personBiographicalRepository = personBiographicalRepository;
        this.personContactRepository = personContactRepository;
        this.personRelationRepository = personRelationRepository;
        this.userActivityLogRepository = userActivityLogRepository;
        this.familyTreeActivityRequestRepository = familyTreeActivityRequestRepository;
    }
    public Person save(Person person,PersonAddress personAddress, PersonBiographical personBiographical,
                       PersonContact personContact) {

        // Save Person Address , Contact and Biographical Information
        personAddress = personAddressRepository.save(personAddress);
        personBiographical = personBiographicalRepository.save(personBiographical);
        personContact = personContactRepository.save(personContact);

        person.setPersonContact(personContact);
        person.setPersonBiographical(personBiographical);
        person.setPersonAddress(personAddress);

        // Save Person
        person = personRepository.save(person);

        return person;
    }


    @Transactional
    public Person save(Person person) {
        return personRepository.save(person);
    }
    public Person findByNodeId(String nodeId) {
        return personRepository.findPersonByNodeid(nodeId);
    }
    public Person findOne(Long id) {
        return personRepository.findOne(id);
    }
    public List<Object[]> findFamilyPersons(Long family_tree_id) {
        return personRepository.findPersonByFamilyTreeId(family_tree_id);
    }

}