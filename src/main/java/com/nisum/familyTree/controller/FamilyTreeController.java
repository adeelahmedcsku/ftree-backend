package com.nisum.familyTree.controller;

import com.nisum.familyTree.dto.*;
import com.nisum.familyTree.model.*;
import com.nisum.familyTree.repository.*;
import com.nisum.familyTree.service.FamilyTreeService;
import com.nisum.familyTree.service.PersonRelationService;
import com.nisum.familyTree.service.PersonService;
import com.nisum.familyTree.util.PersonUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/familyTree")
public class FamilyTreeController {

    private FamilyTreeService familyTreeService;
    private PersonService personService;
    private PersonRelationService personRelationService;
    private ModelMapper modelMapper;
    private PersonUtil personUtil;
    private UserChangeRequestRepository userChangeRequestRepository;
    private UserPreferenceRepository userPreferenceRepository;
    private PersonContactRepository personContactRepository;
    private PersonAddressRepository personAddressRepository;
    private PersonBiographicalRepository personBiographicalRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    public FamilyTreeController(FamilyTreeService familyTreeService, ModelMapper modelMapper,
                                PersonService personService, PersonUtil personUtil,
                                PersonRelationService personRelationService,
                                UserChangeRequestRepository userChangeRequestRepository, UserPreferenceRepository userPreferenceRepository, PersonContactRepository personContactRepository, PersonAddressRepository personAddressRepository, PersonBiographicalRepository personBiographicalRepository) {

        this.familyTreeService = familyTreeService;
        this.personService = personService;
        this.modelMapper = modelMapper;
        this.personRelationService = personRelationService;
        this.personUtil = personUtil;
        this.userChangeRequestRepository = userChangeRequestRepository;
        this.userPreferenceRepository = userPreferenceRepository;
        this.personContactRepository = personContactRepository;
        this.personAddressRepository = personAddressRepository;
        this.personBiographicalRepository = personBiographicalRepository;
    }

    @RequestMapping(value = "/{id}/persons", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<PersonDtoTest> getFamilyTreePersonsNew(@PathVariable Long id) {
        List<PersonDtoTest> personList = new ArrayList<>();
        Long familyTreeId = 1L;//TODO Hard Code Id
        List<Object[]> allPersons = personService.findFamilyPersons(familyTreeId);
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        List<PersonDtoTest> persons = new ArrayList<>();
        for (Object[] obj : allPersons) {
            PersonDtoTest eq = new PersonDtoTest();
            eq.setId(Long.parseLong(String.valueOf(obj[0])));
            eq.setFname(String.valueOf(obj[1]));
            eq.setSname(String.valueOf(obj[2]));
            eq.setBirthDay(String.valueOf(obj[3]));
            eq.setBirthMonth(String.valueOf(obj[4]));
            eq.setBirthYear(String.valueOf(obj[5]));
            eq.setDeathDay(String.valueOf(obj[6]));
            eq.setDeathMonth(String.valueOf(obj[7]));
            eq.setDeathYear(String.valueOf(obj[8]));
            eq.setFamilyTreeId(Long.parseLong(String.valueOf(obj[9])));
            eq.setGender(String.valueOf(obj[10]));
            eq.setLpost(String.valueOf(obj[11]));
            eq.setTpost(String.valueOf(obj[12]));
            eq.setNodeid(String.valueOf(obj[13]));
            eq.setPersonAddressId(Long.parseLong(String.valueOf(obj[14])));
            eq.setPersonBiographicalId(Long.parseLong(String.valueOf(obj[15])));
            eq.setPersonContactId(Long.parseLong(String.valueOf(obj[16])));

            eq.setPhotourl(String.valueOf(obj[17]));
            eq.setIsApproved(Boolean.parseBoolean(String.valueOf(obj[18])));
            eq.setIsliving(Boolean.parseBoolean(String.valueOf(obj[19])));
            eq.setUserId(Long.parseLong(String.valueOf(obj[20])));
            eq.setCreatedBy(String.valueOf(obj[21]));
            personList.add(eq);
        }

        if (!"admin".equals(userName)) {
            List<PersonDtoTest> approvedPersons = personList.stream()
                    .filter(person -> person.isIsApproved() && !userName.equals(person.getCreatedBy()))
                    .collect(Collectors.toList());

            persons.addAll(approvedPersons);

            List<PersonDtoTest> userPersons = personList.stream()
                    .filter(person -> userName.equals(person.getCreatedBy()))
                    .collect(Collectors.toList());

            persons.addAll(userPersons);
        } else {
            persons = personList;
        }

        return persons;

    }

    @RequestMapping(value = "/{id}/relations", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<PersonRelationDto> getFamilyTreeRelationsNew(@PathVariable Long id) {
        //  FamilyTree familyTree = familyTreeService.findOne(id);
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        List<PersonRelationDto> personRelationDtos = new ArrayList<>();
        List<PersonRelationDto> relations = new ArrayList<>();
        Long familyTreeId = 1L;//TODO Hard Code Id
        List<Object[]> allRelations = personRelationService.findRelationByFamilyTreeId(familyTreeId);


        for (Object[] obj : allRelations) {
            PersonRelationDto eq = new PersonRelationDto();
            eq.setRelationId(Long.parseLong(String.valueOf(obj[0])));
            eq.setCreatedBy(String.valueOf(obj[1]));
            eq.setLastModifiedBy(String.valueOf(obj[3]));

            eq.setDest(String.valueOf(obj[5]));
            eq.setDestpos(String.valueOf(obj[6]));
            eq.setIsApproved(Boolean.parseBoolean(String.valueOf(obj[7])));
            eq.setRelation(String.valueOf(obj[8]));
            eq.setSource(String.valueOf(obj[9]));
            eq.setSourcepos(String.valueOf(obj[10]));
            eq.setFamilyTreeId(Long.parseLong(String.valueOf(obj[11])));
            eq.setPartnerId(Long.parseLong(String.valueOf(obj[12])));
            eq.setPersonId(Long.parseLong(String.valueOf(obj[13])));

            personRelationDtos.add(eq);
        }

        if (!"admin".equals(userName)) {
            List<PersonRelationDto> approvedRelations = personRelationDtos.stream()
                    .filter(relation -> relation.isApproved() && !userName.equals(relation.getCreatedBy()))
                    .collect(Collectors.toList());

            relations.addAll(approvedRelations);

            List<PersonRelationDto> userRelations = personRelationDtos.stream()
                    .filter(relation -> userName.equals(relation.getCreatedBy()))
                    .collect(Collectors.toList());

            relations.addAll(userRelations);
        } else {
            relations = personRelationDtos;
        }

        return relations;
    }

    @RequestMapping(value = "/{id}/changes", method = RequestMethod.GET)
    public List<UserChangeRequestDto> getFamilyTreeChanges(@PathVariable Long id) {
        List<UserChangeRequest> changes = (List<UserChangeRequest>) userChangeRequestRepository.findAll();
        List<UserChangeRequestDto> changesList = new ArrayList<UserChangeRequestDto>();

        for (UserChangeRequest change : changes) {
            UserChangeRequestDto changeDto = modelMapper.map(change, UserChangeRequestDto.class);
            User user = change.getUser();
            changeDto.setUserId(user.getId());
            changeDto.setCreatedDate(change.getCreatedDate().toString());
            changeDto.setUserName(user.getLastName() + " " + user.getFirstName());
            changesList.add(changeDto);
        }

        return changesList;
    }

    @RequestMapping(value = "/userPreference", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<UserPreferenceDto> getUserPreference(Long id) {

        List<UserPreference> userPreferenceList = new ArrayList<UserPreference>();
        List<UserPreferenceDto> userPreferenceDtoList = new ArrayList<UserPreferenceDto>();
        userPreferenceList = userPreferenceRepository.findAllUserPreferenceByUserId(id);
        for (UserPreference userPreference : userPreferenceList) {
            UserPreferenceDto userPreferenceDto = new UserPreferenceDto();
            userPreferenceDto.setUserId(userPreference.getUser().getId());
            userPreferenceDto.setId(userPreference.getId());
            userPreferenceDto.setKeyName(userPreference.getKeyName());
            userPreferenceDto.setValue(userPreference.getValue());
            userPreferenceDtoList.add(userPreferenceDto);
        }

        return userPreferenceDtoList;
    }

    @RequestMapping(value = "/{id}/familyDetail", method = RequestMethod.GET)
    public FamilyTreeDto getFamilyTreeDetail(@PathVariable Long id, FamilyTree familyTree) {
        familyTree = familyTreeService.findOne(id);
        FamilyTreeDto familyTreeDto = modelMapper.map(familyTree, FamilyTreeDto.class);
        if (familyTree.getUser() != null) {
            familyTreeDto.setUserId(familyTree.getUser().getId());
        }
        return familyTreeDto;
    }

    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public FamilyTreeDto saveFamilyTree(@RequestBody FamilyTreeDto familyTreeDto) {
        familyTreeDto = familyTreeService.saveWithAdditionalInfo(familyTreeDto);
        return familyTreeDto;
    }

    @RequestMapping(value = "/inviteLink", method = RequestMethod.POST)
    public ResponseEntity<?> inviteFamilyTree(@RequestBody InviteLinkDto inviteLinkDto) {
        ResponseEntity responseEntity = familyTreeService.InviteLink(inviteLinkDto);
        return responseEntity;
    }

    @RequestMapping(value = "/{personId}/contacts", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<PersonContactDto> getFamilyTreeContacts(@PathVariable Long personId) {

        List<PersonContact> listContacts = personContactRepository.findPersonContactById(personId);
        List<PersonContactDto> listContactsDto = new ArrayList<>();

        for (PersonContact contact : listContacts) {
            PersonContactDto personContactDto = modelMapper.map(contact, PersonContactDto.class);
            listContactsDto.add(personContactDto);
        }

        return listContactsDto;

    }

    @RequestMapping(value = "/{personId}/biographical", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<PersonBiographicalDto> getFamilyTreeBiographical(@PathVariable Long personId) {

        List<PersonBiographical> listBiographical = personBiographicalRepository.findPersonBiographicalById(personId);
        List<PersonBiographicalDto> listBiographicalDto = new ArrayList<>();

        for (PersonBiographical biographical : listBiographical) {
            PersonBiographicalDto personBiographicalDto = modelMapper.map(biographical, PersonBiographicalDto.class);
            listBiographicalDto.add(personBiographicalDto);
        }

        return listBiographicalDto;

    }

}