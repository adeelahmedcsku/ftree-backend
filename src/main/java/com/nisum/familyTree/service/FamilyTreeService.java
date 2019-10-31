package com.nisum.familyTree.service;

import com.nisum.familyTree.dto.*;
import com.nisum.familyTree.enums.PropertyName;
import com.nisum.familyTree.model.*;
import com.nisum.familyTree.repository.*;
import com.nisum.familyTree.util.EmailUtil;
import com.nisum.familyTree.util.PersonUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import javax.transaction.Transactional;
import javax.xml.bind.DatatypeConverter;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service("familyTreeService")
public class FamilyTreeService {

    @Value("${imagePath}")
    String imagePath;
    @Value("${websitelink}")
    String websitelink;

    private EmailUtil emailUtil;
    private UserRepository userRepository;
    private FamilyTreeRepository familyTreeRepository;
    private PersonRelationRepository personRelationRepository;
    private UserActivityLogRepository userActivityLogRepository;
    private UserChangeRequestRepository userChangeRequestRepository;
    private PersonRepository personRepository;
    private PersonService personService;
    private PersonUtil personUtil;
    private ModelMapper modelMapper;
    private Logger logger;
    private UserPreferenceRepository userPreferenceRepository;
    private EmailService emailService;


    @Autowired
    public FamilyTreeService(FamilyTreeRepository familyTreeRepository, PersonService personService,
                             PersonUtil personUtil, ModelMapper modelMapper,
                             PersonRepository personRepository,
                             PersonRelationRepository personRelationRepository,
                             UserRepository userRepository,
                             UserActivityLogRepository userActivityLogRepository, EmailUtil emailUtil,
                             Logger logger, UserChangeRequestRepository userChangeRequestRepository,UserPreferenceRepository userPreferenceRepository,EmailService emailService) {
        this.familyTreeRepository = familyTreeRepository;
        this.personService = personService;
        this.personUtil = personUtil;
        this.modelMapper = modelMapper;
        this.personRelationRepository = personRelationRepository;
        this.personRepository = personRepository;
        this.userRepository = userRepository;
        this.userActivityLogRepository = userActivityLogRepository;
        this.logger = logger;
        this.emailUtil = emailUtil;
        this.userChangeRequestRepository = userChangeRequestRepository;
        this.userPreferenceRepository=userPreferenceRepository;
        this.emailService=emailService;
    }

    public FamilyTree save(FamilyTree familyTree) {
        return familyTreeRepository.save(familyTree);
    }

    @Transactional
    public FamilyTreeDto saveWithAdditionalInfo(FamilyTreeDto familyTreeDto) {

        try {
            Set<PersonDto> familyPersons = familyTreeDto.getPersons();
            Set<PersonRelationDto> familyRelations = familyTreeDto.getRelations();
            Set<PersonDto> persons = new HashSet<PersonDto>();
            Set<PersonRelationDto> relations = new HashSet<PersonRelationDto>();
            List<UserActivityLog> activityList = new ArrayList<>();
            activityList = getPersonPersonalChanges(familyTreeDto);
            FamilyTree familyTree = familyTreeRepository.findOne(familyTreeDto.getId());
            Set<UserPreferenceDto> userPreferences=familyTreeDto.getPreference();
            //User user = userRepository.findOne(familyTreeDto.getUserId());
            String userName = SecurityContextHolder.getContext().getAuthentication().getName();
            User user = userRepository.findByUserName(userName);

//		    Set<PersonRelationDto> relations = relationList.stream()
//				.filter(relation -> personId.equals(relation.getDest()))
//				.collect(Collectors.toSet());

            Set<PersonDto> deletedFamilyPersons = familyTreeDto.getPersons().stream().filter(person -> (person.isIsdeleted() == true && person.getPersonId() != null && person.getPersonId() > 0)).collect(Collectors.toSet());
            Set<PersonRelationDto> deletedFamilyRelations = familyTreeDto.getRelations().stream().filter(relation -> (relation.isIsdeleted() == true && relation.getRelationId() != null && relation.getRelationId() > 0)).collect(Collectors.toSet());

            for (UserPreferenceDto userPreference : userPreferences) {
                UserPreference uPreference = new UserPreference();
//                User userobj= userRepository.findOne(userPreference.getUserId());
//                if(!userobj.getUserName().equals(userName)){
//                    throw new Exception("User should be same...");
//                }
                uPreference.setId(userPreference.getId());
                uPreference.setUser(user);
                uPreference.setValue(userPreference.getValue());
                uPreference.setKeyName(userPreference.getKeyName());
                uPreference.setLastModifiedDate(LocalDateTime.now());
                uPreference.setLastModifiedBy(userName);
                userPreferenceRepository.save(uPreference);
            }
            if (deletedFamilyRelations != null && deletedFamilyRelations.size() > 0) {
                for (PersonRelationDto dto : deletedFamilyRelations) {
                    //PersonRelation relation = modelMapper.map(dto, PersonRelation.class);
                    //relation.setId(dto.getRelationId());
                    PersonRelation relation = personRelationRepository.findOne(dto.getRelationId());
                    Long personId = dto.getPersonId();
                    Person person = personRepository.findOne(personId);

                    if(relation != null) {
                        UserActivityLog activity = getActivityLog(familyTree, user, person.getName() + " relation delete",
                                "", relation.getPartnerRelationType().toString(), "Delete relation", "Relation");
                        activityList.add(activity);
                        personRelationRepository.delete(relation);
                    }
                }
            }

            if (deletedFamilyPersons != null && deletedFamilyPersons.size() > 0) {
                for (PersonDto dto : deletedFamilyPersons) {
                    Person person = personUtil.getPerson(dto);
                    person.setId(dto.getPersonId());
                    try {

                        UserActivityLog activity = getActivityLog(person.getFamilyTree(), user, person.getName() + " person deleted",
                                "", person.getName(), "Delete person", "Person");
                        activityList.add(activity);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    personRepository.delete(person);
                }
            }

            for (PersonDto dto : familyPersons) {
                if (!dto.isIsdeleted()) {
                    if (dto.getPersonId() == null || dto.getPersonId() <= 0) {
                        Person person = personUtil.getPerson(dto);
                        UserActivityLog activity = getActivityLog(familyTree, user, person.getName() + " person added",
                                person.getName(), "", "Add person", "Person");
                        activityList.add(activity);
                    }
                    persons.add(dto);
                }
            }

            for (PersonRelationDto dto : familyRelations) {
                if (!dto.isIsdeleted()) {
                    if (dto.getRelationId() == null || dto.getRelationId() <= 0) {
                        Long personId = dto.getPersonId();
                        if (personId != null && personId > 0) {
                            Person person = personRepository.findOne(personId);

                            UserActivityLog activity = getActivityLog(familyTree, user, person.getName() + " relation added",
                                    dto.getRelation(), "", "Add relation", "Relation");
                            activityList.add(activity);
                        }
                    }
                    relations.add(dto);
                }
            }

            Set<PersonRelationDto> updatedPersonRelations = new HashSet<PersonRelationDto>();
            Set<PersonDto> updatedPersons = new HashSet<PersonDto>();

            for (PersonDto personDto : persons) {

                Person person = personUtil.getPerson(personDto);
                PersonAddress personAddress = personUtil.getAddress(personDto);
                PersonBiographical personBiographical = personUtil.getPersonBiographical(personDto);
                PersonContact personContact = personUtil.getPersonContact(personDto);
                // Save Person with Address , Biography and Contact Info
                String personPhotoUrl="";
                if (!person.getPhotourl().isEmpty() && !person.getPhotourl().contains("/PersonImages/"))
                {
                    personPhotoUrl="/PersonImages/" + savePersonImage(person.getPhotourl(), person.getNodeid());
                }
                else
                    personPhotoUrl=person.getPhotourl();


                // User Change Request
                if (!"admin".equals(userName)) {
                    if (personDto.getPersonId() != null && personDto.getPersonId() > 0) {
                        person = personService.findOne(personDto.getPersonId());
                        personAddress = person.getPersonAddress();
                        personBiographical = person.getPersonBiographical();
                        personContact = person.getPersonContact();
                        personDto.setPhotourl(personPhotoUrl);
                        List<UserChangeRequest> changes = getUserChangeRequests(familyTreeDto, person, personDto);
                        userChangeRequestRepository.save(changes);
                    }
                }
                person.setPhotourl(personPhotoUrl);
                if(personDto.getPersonId()!=null) {
                    Person persondb = personService.findOne(personDto.getPersonId());
                    if (!person.getPhotourl().equals(persondb.getPhotourl())) {
                        UserActivityLog activity = getActivityLog(familyTree, user, "photo change",
                                person.getPhotourl(), persondb.getPhotourl(), "Save", PropertyName.PHOTO.getCode());
                        activityList.add(activity);
                    }
                }

                person = personService.save(person, personAddress, personBiographical, personContact);

                personDto = modelMapper.map(person, PersonDto.class);
                personDto.setPersonId(person.getId());
                updatedPersons.add(personDto);
            }
            for (PersonDto personDto : updatedPersons) {
                Set<PersonRelation> filterRelations = personUtil.getPersonRelations(relations, personDto.getNodeid());
                for (PersonRelation relation : filterRelations) {
                    relation = personRelationRepository.save(relation);
                    PersonRelationDto relationDto = modelMapper.map(relation, PersonRelationDto.class);
                    relationDto.setRelationId(relation.getId());
                    updatedPersonRelations.add(relationDto);
                }
            }

            // if user add person the add request for approval
//			if(person.getUser() != null && person.getUser().getId() > 1) {
//				UserActivityRequest familyTreeActivityRequest = geFamilyTreeActivityRequest(person);
//				familyTreeActivityRequestRepository.save(familyTreeActivityRequest);
//			}

            //UserActivityLog activity = getActivityLog(familyTree, user, "Save Family Tree",
                 //   "", "", "Save", PropertyName.FAMILY_TREE.getCode());
           // activityList.add(activity);

            userActivityLogRepository.save(activityList);

            familyTreeDto.setPersons(updatedPersons);
            familyTreeDto.setRelations(updatedPersonRelations);
        } catch (Exception e) {
            //logger.log(e);
            e.printStackTrace();
        }

        return familyTreeDto;
    }

    private String createLink(String nodeId){
        return websitelink+"?nodeid="+nodeId;
    }

    public FamilyTree findOne(Long id) {
        return familyTreeRepository.findOne(id);
    }

    private List<UserChangeRequest> getUserChangeRequests(FamilyTreeDto familyTreeDto, Person dbPerson, PersonDto person) {

        List<UserChangeRequest> changes = new ArrayList<UserChangeRequest>();
        UserChangeRequest change = new UserChangeRequest();
        FamilyTree familyTree = familyTreeRepository.findOne(familyTreeDto.getId());
        //User user = userRepository.findOne(familyTreeDto.getUserId());
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUserName(userName);

        //get Biographical info

         Long biographicalId =  person.getPersonBiographicalId();
        PersonBiographical personBiographical =  dbPerson.getPersonBiographical();
        PersonContact personContact=dbPerson.getPersonContact();


        if (dbPerson.getId() != null && dbPerson.getId() > 0) {


            if (dbPerson.getFirstName() != null && !dbPerson.getFirstName().equals(person.getFname())) {
                change = getUserChangeRequest(familyTree, user, "first name change",
                        person.getFname(), dbPerson.getFirstName(), "Change", PropertyName.FIRST_NAME.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);

            }
            if (dbPerson.getLastName() != null && !dbPerson.getLastName().equals(person.getSname())) {
                change = getUserChangeRequest(familyTree, user, "last name change",
                        person.getSname(), dbPerson.getLastName(), "Change", PropertyName.LAST_NAME.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);

            }
//                if (dbPerson.getTpost() != null && !dbPerson.getTpost().equals(person.getTpost())) {
//                    change = getUserChangeRequest(familyTree, user, "top position change",
//                            person.getTpost(), dbPerson.getTpost(), "Change",PropertyName.TOP_POSITION.getCode(),dbPerson.getId(),"Person Basic Info");
//                    change.setNodeid(person.getNodeid());
//                    changes.add(change);
//
//                }
//                if (dbPerson.getLpost() != null && !dbPerson.getLpost().equals(person.getLpost())) {
//                    change = getUserChangeRequest(familyTree, user, "left position change",
//                            person.getLpost(), dbPerson.getLpost(), "Change",PropertyName.LEFT_POSITION.getCode(),dbPerson.getId(),"Person Basic Info");
//                    change.setNodeid(person.getNodeid());
//                    changes.add(change);
//
//                }
            //PersonRelation.PartnerRelationType.valueOf(personRelationDto.getRelation().toUpperCase())
            if (dbPerson.getGender() != null && !dbPerson.getGender().equals(Person.Gender.valueOf(person.getGender()))) {
                change = getUserChangeRequest(familyTree, user, "gender change",
                        person.getGender(), dbPerson.getGender().toString(), "Change", PropertyName.GENDER.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);

            }
            if (!dbPerson.isIsliving() == person.isIsliving()) {
                change = getUserChangeRequest(familyTree, user, "is living change",
                        person.isIsliving() + "", dbPerson.isIsliving() + "", "Change", PropertyName.IS_LIVING.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);

            }
            if (!dbPerson.isApproved() == person.isIsApproved()) {
                change = getUserChangeRequest(familyTree, user, "is approve change",
                        person.isIsApproved() + "", dbPerson.isApproved() + "", "Change", PropertyName.IS_APPROVED.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);

            }
          //  if (!person.getPhotourl().isEmpty() && !person.getPhotourl().contains("/PersonImages/"))
          //      person.setPhotourl("/PersonImages/" + savePersonImage(person.getPhotourl(), person.getNodeid()));

            if (dbPerson.getPhotourl() == null || (!person.getPhotourl().isEmpty() && !dbPerson.getPhotourl().equals(person.getPhotourl()))) {
                change = getUserChangeRequest(familyTree, user, "photo change",
                        person.getPhotourl(), dbPerson.getPhotourl(), "Change", PropertyName.PHOTO.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
               changes.add(change);

            }
            if((person.getPhotourl() == null || person.getPhotourl().isEmpty()) && !dbPerson.getPhotourl().isEmpty())
            {
                change = getUserChangeRequest(familyTree, user, "photo change",
                        person.getPhotourl(), dbPerson.getPhotourl(), "Change", PropertyName.PHOTO.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);
            }
            if (dbPerson.getBirthYear() != null && !dbPerson.getBirthYear().equals(person.getBirthYear())) {
                change = getUserChangeRequest(familyTree, user, "birth year change",
                        person.getBirthYear(), dbPerson.getBirthYear(), "Change", PropertyName.BIRTH_YEAR.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);

            }
            if (dbPerson.getBirthMonth() != null && !dbPerson.getBirthMonth().equals(person.getBirthMonth())) {
                change = getUserChangeRequest(familyTree, user, "birth month change",
                        person.getBirthMonth(), dbPerson.getBirthMonth(), "Change", PropertyName.BIRTH_MONTH.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);

            }
            if (dbPerson.getBirthDay() != null && !dbPerson.getBirthDay().equals(person.getBirthDay())) {
                change = getUserChangeRequest(familyTree, user, "birth day change",
                        person.getBirthDay(), dbPerson.getBirthDay(), "Change", PropertyName.BIRTH_DAY.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);

            }
            if (dbPerson.getDeathYear() != null && !dbPerson.getDeathYear().equals(person.getDeathYear())) {
                change = getUserChangeRequest(familyTree, user, "death year change",
                        person.getDeathYear(), dbPerson.getDeathYear(), "Change", PropertyName.DEATH_YEAR.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);

            }
            if (dbPerson.getDeathMonth() != null && !dbPerson.getDeathMonth().equals(person.getDeathMonth())) {
                change = getUserChangeRequest(familyTree, user, "death month change",
                        person.getDeathMonth(), dbPerson.getDeathMonth(), "Change", PropertyName.DEATH_MONTH.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);

            }
            if (dbPerson.getDeathDay() != null && !dbPerson.getDeathDay().equals(person.getDeathDay())) {
                change = getUserChangeRequest(familyTree, user, "death day change",
                        person.getDeathDay(), dbPerson.getDeathDay(), "Change", PropertyName.DEATH_DAY.getCode(), dbPerson.getId(), "Person Basic Info");
                change.setNodeid(person.getNodeid());
                changes.add(change);

            }
            // Bio grpahical info
                if(!personBiographical.getBionotes().equals(person.getBionotes())){
                    change = getUserChangeRequest(familyTree, user, "Bio notes Change",
                            person.getBionotes(), personBiographical.getBionotes(), "Change", PropertyName.BIO_NOTES.getCode(), personBiographical.getId(), "Biographical Info");
                    change.setNodeid(person.getNodeid());
                    changes.add(change);
                }

                if(!personBiographical.getBirthplace().equals(person.getBirthplace())){
                    change = getUserChangeRequest(familyTree, user, "Birth Place Change",
                            person.getBirthplace(), personBiographical.getBirthplace(), "Change", PropertyName.BIRTH_PLACE.getCode(), personBiographical.getId(), "Biographical Info");
                    change.setNodeid(person.getNodeid());
                    changes.add(change);
                }
                if(!personBiographical.getProfession().equals(person.getProfession())){
                    change = getUserChangeRequest(familyTree, user, "Profession Change",
                            person.getProfession(), personBiographical.getProfession(), "Change", PropertyName.PROFESSION.getCode(), personBiographical.getId(), "Biographical Info");
                    change.setNodeid(person.getNodeid());
                    changes.add(change);
                }

                if(!personBiographical.getCompany().equals(person.getCompany())){
                    change = getUserChangeRequest(familyTree, user, "Company Change",
                            person.getCompany(), personBiographical.getCompany(), "Change", PropertyName.COMPANY.getCode(), personBiographical.getId(), "Biographical Info");
                    change.setNodeid(person.getNodeid());
                    changes.add(change);
                }
                if(!personBiographical.getInterests().equals(person.getInterests())){
                    change = getUserChangeRequest(familyTree, user, "Interest Change",
                            person.getInterests(), personBiographical.getInterests(), "Change", PropertyName.INTEREST.getCode(), personBiographical.getId(), "Biographical Info");
                    change.setNodeid(person.getNodeid());
                    changes.add(change);
                }
                // end of the bio graphical information

                // start of the contact information.
                if(!personContact.getEmail().equals(person.getEmail())){
                    change = getUserChangeRequest(familyTree, user, "Email Change",
                            person.getEmail(), personContact.getEmail(), "Change", PropertyName.EMAIL.getCode(), personContact.getId(), "Contact Info");
                    change.setNodeid(person.getNodeid());
                    changes.add(change);
                }
                if(!personContact.getWebsite().equals(person.getWebsite())){
                    change = getUserChangeRequest(familyTree, user, "Website Change",
                            person.getWebsite(), personContact.getWebsite(), "Change", PropertyName.WEBSITE.getCode(), personContact.getId(), "Contact Info");
                    change.setNodeid(person.getNodeid());
                    changes.add(change);
                }
                if(!personContact.getTel().equals(person.getTel())){
                    change = getUserChangeRequest(familyTree, user, "Home telephone Change",
                            person.getTel(), personContact.getTel(), "Change", PropertyName.HOME_TEL.getCode(), personContact.getId(), "Contact Info");
                    change.setNodeid(person.getNodeid());
                    changes.add(change);
                }
                if(!personContact.getMobile().equals(person.getMobile())){
                    change = getUserChangeRequest(familyTree, user, "Mobile Phone Change",
                            person.getMobile(), personContact.getMobile(), "Change", PropertyName.MOBILE.getCode(), personContact.getId(), "Contact Info");
                    change.setNodeid(person.getNodeid());
                    changes.add(change);
                }
             }

        return changes;
    }

    private List<UserActivityLog> getPersonPersonalChanges(FamilyTreeDto familyTreeDto) {

        List<UserActivityLog> changes = new ArrayList<UserActivityLog>();
        Set<PersonDto> familyPersons = familyTreeDto.getPersons();
        UserActivityLog activity = null;
        FamilyTree familyTree = familyTreeRepository.findOne(familyTreeDto.getId());
        //User user = userRepository.findOne(familyTreeDto.getUserId());
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUserName(userName);

        for (PersonDto person : familyPersons) {
            Long personId = person.getPersonId();

            if (personId != null && personId > 0) {
                Person dbPerson = personService.findOne(personId);

                if (dbPerson.getFirstName() != null && !dbPerson.getFirstName().equals(person.getFname())) {
                    activity = getActivityLog(familyTree, user, "first name change",
                            person.getFname(), dbPerson.getFirstName(), "Save", PropertyName.FIRST_NAME.getCode());
                    changes.add(activity);
                }
                if (dbPerson.getLastName() != null && !dbPerson.getLastName().equals(person.getSname())) {
                    activity = getActivityLog(familyTree, user, "last name change",
                            person.getSname(), dbPerson.getLastName(), "Save", PropertyName.LAST_NAME.getCode());
                    changes.add(activity);
                }
//                if (dbPerson.getTpost() != null && !dbPerson.getTpost().equals(person.getTpost())) {
//                    activity = getActivityLog(familyTree, user, "top position change",
//                            person.getTpost(), dbPerson.getTpost(), "Save",PropertyName.TOP_POSITION.getCode());
//                    changes.add(activity);
//                }
//                if (dbPerson.getLpost() != null && !dbPerson.getLpost().equals(person.getLpost())) {
//                    activity = getActivityLog(familyTree, user, "left position change",
//                            person.getLpost(), dbPerson.getLpost(), "Save",PropertyName.LEFT_POSITION.getCode());
//                    changes.add(activity);
//                }
                //PersonRelation.PartnerRelationType.valueOf(personRelationDto.getRelation().toUpperCase())
                if (dbPerson.getGender() != null && !dbPerson.getGender().equals(Person.Gender.valueOf(person.getGender()))) {
                    activity = getActivityLog(familyTree, user, "gender change",
                            person.getGender(), dbPerson.getGender().toString(), "Save", PropertyName.GENDER.getCode());
                    changes.add(activity);
                }
                if (!dbPerson.isIsliving() == person.isIsliving()) {
                    activity = getActivityLog(familyTree, user, "is living change",
                            person.isIsliving() + "", dbPerson.isIsliving() + "", "Save", PropertyName.IS_LIVING.getCode());
                    changes.add(activity);
                }
                if (!dbPerson.isApproved() == person.isIsApproved()) {
                    activity = getActivityLog(familyTree, user, "is approve change",
                            person.isIsApproved() + "", dbPerson.isApproved() + "", "Save", PropertyName.IS_APPROVED.getCode());
                    changes.add(activity);
                }
               /* if (!person.getPhotourl().isEmpty() && !person.getPhotourl().contains("/PersonImages/"))
                    person.setPhotourl("/PersonImages/" + savePersonImage(person.getPhotourl(), person.getNodeid()));

                if (!dbPerson.getPhotourl().equals(person.getPhotourl())) {
                    activity = getActivityLog(familyTree, user, "photo change",
                            person.getPhotourl(), dbPerson.getPhotourl(), "Save", PropertyName.PHOTO.getCode());
                    changes.add(activity);
                }*/
                if (dbPerson.getBirthYear() != null && !dbPerson.getBirthYear().equals(person.getBirthYear())) {
                    activity = getActivityLog(familyTree, user, "birth year change",
                            person.getBirthYear(), dbPerson.getBirthYear(), "Save", PropertyName.BIRTH_YEAR.getCode());
                    changes.add(activity);
                }
                if (dbPerson.getBirthMonth() != null && !dbPerson.getBirthMonth().equals(person.getBirthMonth())) {
                    activity = getActivityLog(familyTree, user, "birth month change",
                            person.getBirthMonth(), dbPerson.getBirthMonth(), "Save", PropertyName.BIRTH_MONTH.getCode());
                    changes.add(activity);
                }
                if (dbPerson.getBirthDay() != null && !dbPerson.getBirthDay().equals(person.getBirthDay())) {
                    activity = getActivityLog(familyTree, user, "birth day change",
                            person.getBirthDay(), dbPerson.getBirthDay(), "Save", PropertyName.BIRTH_DAY.getCode());
                    changes.add(activity);
                }
                if (dbPerson.getDeathYear() != null && !dbPerson.getDeathYear().equals(person.getDeathYear())) {
                    activity = getActivityLog(familyTree, user, "death year change",
                            person.getDeathYear(), dbPerson.getDeathYear(), "Save", PropertyName.DEATH_YEAR.getCode());
                    changes.add(activity);
                }
                if (dbPerson.getDeathMonth() != null && !dbPerson.getDeathMonth().equals(person.getDeathMonth())) {
                    activity = getActivityLog(familyTree, user, "death month change",
                            person.getDeathMonth(), dbPerson.getDeathMonth(), "Save", PropertyName.DEATH_MONTH.getCode());
                    changes.add(activity);
                }
                if (dbPerson.getDeathDay() != null && !dbPerson.getDeathDay().equals(person.getDeathDay())) {
                    activity = getActivityLog(familyTree, user, "death day change",
                            person.getDeathDay(), dbPerson.getDeathDay(), "Save", PropertyName.DEATH_DAY.getCode());
                    changes.add(activity);
                }


                if (person.getPersonContactId() != null && person.getPersonContactId() > 0
                        &&
                        (dbPerson.getPersonContact() != null && dbPerson.getPersonContact().getId() > 0)) {

                }
            }
        }
        return changes;
    }

    private UserActivityLog getActivityLog(FamilyTree familyTree, User user, String desc,
                                           String newValue, String oldValue, String action, String propertyName) {
        UserActivityLog userActivityLog = new UserActivityLog();
        userActivityLog.setFamilyTree(familyTree);
        userActivityLog.setUser(user);
        userActivityLog.setAction(action);
        userActivityLog.setDescription(desc);
        userActivityLog.setNewValue(newValue);
        userActivityLog.setOldValue(oldValue);
        userActivityLog.setPropertyName(propertyName);
        userActivityLog.setLogDate(LocalDateTime.now());
        return userActivityLog;
    }

    private UserChangeRequest getUserChangeRequest(FamilyTree familyTree, User user, String desc,
                                                   String newValue, String oldValue, String action, String propertyName,
                                                   Long refId, String refType) {
        UserChangeRequest userChangeRequest = new UserChangeRequest();
        userChangeRequest.setFamilyTree(familyTree);
        userChangeRequest.setUser(user);
        userChangeRequest.setDescription(desc);
        userChangeRequest.setNewValue(newValue);
        userChangeRequest.setOldValue(oldValue);
        userChangeRequest.setAction(action);
        userChangeRequest.setPropertyName(propertyName);
        userChangeRequest.setRefId(refId);
        userChangeRequest.setRefType(refType);
        return userChangeRequest;
    }

    public String savePersonImage(String base64String, String nodeId) {

        String[] strings = base64String.split(",");
        String extension;
        switch (strings[0]) {//check image's extension
            case "data:image/jpeg;base64":
                extension = "jpeg";
                break;
            case "data:image/png;base64":
                extension = "png";
                break;
            case "data:image/jpg;base64":
                extension = "jpg";
                break;
            case "data:image/bmp;base64":
                extension = "bmp";
                break;
            default://should write cases for more images types
                extension = "jpg";
                break;
        }
        //convert base64 string to binary data
        byte[] data = DatatypeConverter.parseBase64Binary(strings[1]);
        String imageName = GenerateImageName(nodeId) + "." + extension;
        String path = imagePath + imageName;
        //File file = new File(path);
        // convert byte array back to BufferedImage
        // InputStream in = new ByteArrayInputStream(data);
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        // BufferedImage bImage2 = ImageIO.read(bis);
        try {
            BufferedImage bImageFromConvert = ImageIO.read(bis);
            File f = new File(path);
            if(f.exists() && !f.isDirectory()) {
                imageName = GenerateImageName(nodeId)+"-updated" + "." + extension;
                path = imagePath + imageName;
            }
            ImageIO.write(bImageFromConvert, extension, new File(path));
        } catch (IOException e) {
            e.printStackTrace();
        }

        /*try (OutputStream outputStream = new BufferedOutputStream(new FileOutputStream(file))) {
            outputStream.write(data);
        } catch (IOException e) {
            e.printStackTrace();
        }*/
        return imageName;
    }

    private String GenerateImageName(String nodeId) {
        return nodeId;
    }

    public ResponseEntity<?> InviteLink(InviteLinkDto inviteLinkDto) {

        final StringBuilder subject=new StringBuilder();
        new Thread(() -> {
            //Do whatever
            subject.append("You are Invited to update your family information");
            EmailDto emailDto = emailUtil.prepareToInviteLinkEmail(inviteLinkDto, subject.toString());
            emailService.prepareAndSend(emailDto);

        }).start();

        ResponseEntity<String> responseEntity = new ResponseEntity<>("Email Sent Successfully.",
                HttpStatus.OK);
        return responseEntity;
    }

}
