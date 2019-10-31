package com.nisum.familyTree.util;

import com.nisum.familyTree.dto.*;
import com.nisum.familyTree.model.*;
import com.nisum.familyTree.repository.*;
import com.nisum.familyTree.service.PersonBiographicalService;
import com.nisum.familyTree.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Created by msabir on 7/30/2018.
 */
@Component
public class PersonUtil {

    private ModelMapper modelMapper;
    private UserService userService;
    private FamilyTreeRepository familyTreeRepository;
    private PersonRepository personRepository;
    private PersonAddressRepository personAddressRepository;
    private PersonBiographicalRepository personBiographicalRepository;
    private PersonContactRepository personContactRepository;
    private PersonBiographicalService personBiographicalService;

    @Autowired
    public PersonUtil(PersonRepository personRepository, ModelMapper modelMapper,
                      FamilyTreeRepository familyTreeRepository,
                      UserService userService, PersonAddressRepository personAddressRepository,
                      PersonBiographicalRepository personBiographicalRepository,
                      PersonContactRepository personContactRepository,PersonBiographicalService personBiographicalService) {
        this.modelMapper = modelMapper;
        this.personRepository = personRepository;
        this.familyTreeRepository = familyTreeRepository;
        this.userService = userService;
        this.personAddressRepository = personAddressRepository;
        this.personBiographicalRepository = personBiographicalRepository;
        this.personContactRepository = personContactRepository;
        this.personBiographicalService=personBiographicalService;
    }

    public PersonDto getPersonDto(Person person){

        PersonDto personDto = modelMapper.map(person, PersonDto.class);
        /*personDto.setFamilyTreeId(person.getFamilyTree().getId());

        if(person.getUser() != null) {
            personDto.setUserId(person.getUser().getId());
        }
        if(person.getPersonAddress() != null) {
            personDto.setPersonAddressId(person.getPersonAddress().getId());
        }*/
        if(person.getPersonContact() != null) {
            personDto.setPersonContactId(person.getPersonContact().getId());
        }
        if(person.getPersonBiographical() != null) {
            personDto.setPersonBiographicalId(person.getPersonBiographical().getId());
        }
        personDto.setPersonId(person.getId());
        personDto.setSname(person.getLastName());
        personDto.setFname(person.getFirstName());
        personDto.setNodeinfo(person.getName());
        personDto.setIsApproved(person.isApproved());
        getPersonDetails(personDto,person);

        return personDto;
    }


    public Person getPerson(PersonDto personDto) {

        Person person = modelMapper.map(personDto, Person.class);

        if (personDto.getUserId() != null && personDto.getUserId() > 0) {
            User user = userService.findOne(personDto.getUserId());
            person.setUser(user);
        }
        if (personDto.getPersonId() != null && personDto.getPersonId() > 0) {
            person.setId(personDto.getPersonId());
        }
        person.setFirstName(personDto.getFname());
        person.setLastName(personDto.getSname());
        person.setApproved(personDto.isIsApproved());

        FamilyTree familyTree = familyTreeRepository.findOne(personDto.getFamilyTreeId());
        person.setFamilyTree(familyTree);
        return person;
    }

    public PersonRelation getPersonRelation(PersonDto personDto) {
        PersonRelationDto personRelationDto = personDto.getPersonRelation();
        PersonRelation personRelation = modelMapper.map(personRelationDto, PersonRelation.class);
        Long personId = personRelationDto.getPersonId();
        personRelation.setPartnerRelationType(PersonRelation.PartnerRelationType.valueOf(personRelationDto.getRelation().toUpperCase()));
        personRelation.setPerson(personRepository.findOne(personId));
        personRelation.setFamilyTree(familyTreeRepository.findOne(personRelationDto.getFamilyTreeId()));

//        if (personDto.getUserId() > 1) {
//            personRelation.setApproved(false);
//        } else {
//            personRelation.setApproved(true);
//        }
        return personRelation;
    }

    public PersonRelation getPersonRelation(PersonRelationDto personRelationDto) {
        //PersonRelationDto personRelationDto = personDto.getPersonRelation();
        PersonRelation personRelation = modelMapper.map(personRelationDto, PersonRelation.class);
        personRelation.setId(personRelationDto.getRelationId());
        Long personId = personRelationDto.getPersonId();
        Long partnerId = personRelationDto.getPartnerId();
        personRelation.setPartnerRelationType(PersonRelation.PartnerRelationType.valueOf(personRelationDto.getRelation().toUpperCase()));

        if (personId != null && personId > 0) {
            personRelation.setPerson(personRepository.findOne(personId));
        }
        if (partnerId != null && partnerId > 0) {
            personRelation.setPartner(personRepository.findOne(partnerId));
        }

        personRelation.setFamilyTree(familyTreeRepository.findOne(personRelationDto.getFamilyTreeId()));
        personRelation.setApproved(personRelationDto.isIsApproved());
        return personRelation;
    }

    public PersonAddress getAddress(PersonDto personDto) {
        PersonAddressDto personAddressDto = new PersonAddressDto();
        personAddressDto.setId(personDto.getPersonAddressId());
        personAddressDto.setAddress1(personDto.getAddress1());
        personAddressDto.setAddress2(personDto.getAddress2());
        personAddressDto.setCity(personDto.getCity());
        personAddressDto.setCountry(personDto.getCountry());
        personAddressDto.setFax(personDto.getFax());
        personAddressDto.setZip(personDto.getZip());
        PersonAddress personAddress = modelMapper.map(personAddressDto, PersonAddress.class);
        return personAddress;
    }

    public PersonBiographical getPersonBiographical(PersonDto personDto) {
        PersonBiographicalDto personBiographicalDto = new PersonBiographicalDto();
        PersonBiographical personBiographical;

        if(personDto.getPersonBiographicalId()>0 && personDto.getPersonBiographicalId()!=null)
        {
            personBiographical =  personBiographicalService.findPersonBiographicalByBioId(personDto.getPersonBiographicalId());
            if(!personBiographical.getBirthplace().equals(personDto.getBirthplace()))
            {
                personBiographical.setBirthplace(personDto.getBirthplace());
            }
            if(!personBiographical.getInterests().equals(personDto.getInterests()))
            {
                personBiographical.setInterests(personDto.getInterests());
            }
            if(!personBiographical.getCompany().equals(personDto.getCompany()))
            {
                personBiographical.setCompany(personDto.getCompany());
            }
            if(!personBiographical.getProfession().equals(personDto.getProfession()))
            {
                personBiographical.setProfession(personDto.getProfession());

            }
            if(!personBiographical.getBionotes().equals(personDto.getBionotes()))
            {
                personBiographical.setBionotes(personDto.getBionotes());
            }

                    //.findPersonBiographicalById(personDto.getPersonId()).get(0);
        }
        else {
            personBiographicalDto.setId(personDto.getPersonBiographicalId());
            personBiographicalDto.setBirthplace(personDto.getBirthplace());
            personBiographicalDto.setDeathplace(personDto.getDeathplace());
            personBiographicalDto.setProfession(personDto.getProfession());
            personBiographicalDto.setCompany(personDto.getCompany());
            personBiographicalDto.setInterests(personDto.getInterests());
            personBiographicalDto.setBionotes(personDto.getBionotes());
             personBiographical = modelMapper.map(personBiographicalDto, PersonBiographical.class);
        }


        return personBiographical;
    }

    public PersonContact getPersonContact(PersonDto personDto) {
        PersonContactDto personContactDto = new PersonContactDto();
        personContactDto.setId(personDto.getPersonContactId());
        personContactDto.setEmail(personDto.getEmail());
        personContactDto.setWebsite(personDto.getWebsite());
        personContactDto.setTel(personDto.getTel());
        personContactDto.setMobile(personDto.getMobile());
        PersonContact personContact = modelMapper.map(personContactDto, PersonContact.class);
        return personContact;
    }

    public void getPersonDetails(PersonDto personDto ,Person person) {

        if (personDto.getPersonContactId() != null) {
            PersonContact personContact = person.getPersonContact();
            personDto.setEmail(personContact.getEmail());
            personDto.setWebsite(personContact.getWebsite());
            personDto.setTel(personContact.getTel());
            personDto.setMobile(personContact.getMobile());
        }
        if (personDto.getPersonBiographicalId() != null) {
            PersonBiographical personBiographical = person.getPersonBiographical();
            personDto.setBirthplace(personBiographical.getBirthplace());
            personDto.setDeathplace(personBiographical.getDeathplace());
            personDto.setProfession(personBiographical.getProfession());
            personDto.setCompany(personBiographical.getCompany());
            personDto.setInterests(personBiographical.getInterests());
            personDto.setBionotes(personBiographical.getBionotes());
        }
        if (personDto.getPersonAddressId() != null) {
            PersonAddress personAddress = person.getPersonAddress();
            personDto.setAddress1(personAddress.getAddress1());
            personDto.setAddress2(personAddress.getAddress2());
            personDto.setCity(personAddress.getCity());
            personDto.setCountry(personAddress.getCountry());
            personDto.setPhone1(personAddress.getPhone1());
            personDto.setPhone2(personAddress.getPhone2());
            personDto.setFax(personAddress.getFax());
            personDto.setState(personAddress.getState());
            personDto.setZip(personAddress.getZip());
        }


    }

    public Set<PersonRelation> getPersonRelations(Set<PersonRelationDto> relationList, String personId) {
        Set<PersonRelationDto> relations = relationList.stream()
                .filter(relation -> personId.equals(relation.getDest()))
                .collect(Collectors.toSet());

        Set<PersonRelation> personRelations = new HashSet<PersonRelation>();
        for (PersonRelationDto dto : relations) {

            if (dto.getPersonId() == null || dto.getPersonId() <= 0) {
                Person person = personRepository.findPersonByNodeid(dto.getDest());
                dto.setPersonId(person.getId());
            }
            if (dto.getPartnerId() == null || dto.getPartnerId() <= 0) {
                Person partner = personRepository.findPersonByNodeid(dto.getSource());
                dto.setPartnerId(partner.getId());
            }
            PersonRelation personRelation = getPersonRelation(dto);
            personRelations.add(personRelation);
        }
        return personRelations;
    }
}
