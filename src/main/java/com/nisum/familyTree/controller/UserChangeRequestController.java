package com.nisum.familyTree.controller;


import com.nisum.familyTree.dto.PersonBiographicalDto;
import com.nisum.familyTree.dto.PersonDto;
import com.nisum.familyTree.enums.PropertyName;
import com.nisum.familyTree.model.Person;
import com.nisum.familyTree.model.PersonBiographical;
import com.nisum.familyTree.model.PersonContact;
import com.nisum.familyTree.model.UserChangeRequest;
import com.nisum.familyTree.service.PersonBiographicalService;
import com.nisum.familyTree.service.PersonContactService;
import com.nisum.familyTree.service.PersonService;
import com.nisum.familyTree.service.UserChangeRequestService;
import com.nisum.familyTree.util.PersonUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("userChangeRequest")
public class UserChangeRequestController {
    @Value("${imagePath}")
    String imagePath;
    private ModelMapper modelMapper;
    private UserChangeRequestService userChangeRequestService;
    private PersonService personService;
    private PersonUtil personUtil;
    private PersonBiographicalService personBiographicalService;
    private PersonContactService personContactService;

    @Autowired
    public UserChangeRequestController(ModelMapper modelMapper, UserChangeRequestService userChangeRequestService,
                                       PersonService personService,PersonUtil personUtil,PersonBiographicalService personBiographicalService,PersonContactService personContactService) {
        this.userChangeRequestService = userChangeRequestService;
        this.modelMapper = modelMapper;
        this.personService = personService;
        this.personUtil=personUtil;
        this.personBiographicalService=personBiographicalService;
        this.personContactService=personContactService;

    }

    @RequestMapping(value = "/changeRequest", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateChangeRequest(@Param("nodeId") String nodeId, @Param("status") String status) {
        List<UserChangeRequest> userChangeRequests = userChangeRequestService.findAllChangeRequestForNode(nodeId);


        if (userChangeRequests != null && !userChangeRequests.isEmpty()) {
            Person person = personService.findByNodeId(nodeId);
            // String imageName = person.getNodeid();
            //String path = imagePath;
            if ("reject".equals(status)) {
                for(UserChangeRequest request : userChangeRequests){
                    if (request.getPropertyName().equals(PropertyName.PHOTO.getCode())){
                        if(!request.getNewValue().isEmpty()) {
                            String[] newValue = request.getNewValue().split("/");
                            File fileNew = new File(imagePath + newValue[2]);
                            if (fileNew.exists()) {
                                fileNew.delete();
                            }
                        }

                    }
                }
                userChangeRequestService.deleteUserChangeRequests(userChangeRequests);
                return new ResponseEntity<>("success", HttpStatus.OK);
            } else if ("accept".equals(status)) {

                List<PersonBiographical> personsBiographicallist = new ArrayList<>();
                List<PersonContact> personContactslist =new ArrayList<>();
                try {
                    List<Object[]> personBiographical= personBiographicalService.findPersonBiographicalByPersonId(person.getId());
                    List<Object[]> personContact = personContactService.findPersonContactByPersonId(person.getId());
                    for(Object[] obj : personBiographical){

                        PersonBiographical bio=new PersonBiographical();
                        bio.setId(Long.parseLong(String.valueOf(obj[0])));
                        bio.setBionotes(String.valueOf(obj[1]));
                        bio.setBirthplace(String.valueOf(obj[2]));
                        bio.setCompany(String.valueOf(obj[3]));
                        bio.setInterests(String.valueOf(obj[4]));
                        bio.setProfession(String.valueOf(obj[5]));
                        personsBiographicallist.add(bio);
                    }
                    for(Object[] obj: personContact){

                        PersonContact pContact =new PersonContact();
                        pContact.setId(Long.parseLong(String.valueOf(obj[0])));
                        pContact.setEmail(String.valueOf(obj[1]));
                        pContact.setMobile(String.valueOf(obj[2]));
                        pContact.setTel(String.valueOf(obj[3]));
                        pContact.setWebsite(String.valueOf(obj[4]));
                        personContactslist.add(pContact);

                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
                person.setPersonBiographical(personsBiographicallist.get(0));
                person.setPersonContact(personContactslist.get(0));
                for (UserChangeRequest request : userChangeRequests) {
                    if ("Person Basic Info".equals(request.getRefType())) {

                        if (request.getPropertyName().equals(PropertyName.FIRST_NAME.getCode())) {
                            person.setFirstName(request.getNewValue());
                        } else if (request.getPropertyName().equals(PropertyName.LAST_NAME.getCode())) {
                            person.setLastName(request.getNewValue());
                        } else if (request.getPropertyName().equals(PropertyName.BIRTH_YEAR.getCode())) {
                            person.setBirthYear(request.getNewValue());
                        } else if (request.getPropertyName().equals(PropertyName.DEATH_YEAR.getCode())) {
                            person.setDeathYear(request.getNewValue());
                        } else if (request.getPropertyName().equals(PropertyName.BIRTH_MONTH.getCode())) {
                            person.setBirthMonth(request.getNewValue());
                        } else if (request.getPropertyName().equals(PropertyName.DEATH_MONTH.getCode())) {
                            person.setDeathMonth(request.getNewValue());
                        } else if (request.getPropertyName().equals(PropertyName.BIRTH_DAY.getCode())) {
                            person.setBirthDay(request.getNewValue());
                        } else if (request.getPropertyName().equals(PropertyName.DEATH_DAY.getCode())) {
                            person.setDeathDay(request.getNewValue());
                        } else if (request.getPropertyName().equals(PropertyName.GENDER.getCode())) {
                            person.setGender(Person.Gender.valueOf(request.getNewValue()));
                        } else if (request.getPropertyName().equals(PropertyName.IS_LIVING.getCode())) {
                            person.setIsliving(Boolean.parseBoolean(request.getNewValue()));
                        } else if (request.getPropertyName().equals(PropertyName.PHOTO.getCode())) {
                            if(!request.getOldValue().isEmpty() && !request.getNewValue().isEmpty()) {
                                String[] newValue = request.getNewValue().split("/");
                                File fileNew = new File(imagePath+newValue[2]);
                                String[] oldValue = request.getOldValue().split("/");
                                File fileOld = new File(imagePath + oldValue[2]);
                                if (fileNew.exists()) {
                                    if (fileOld.exists()) {
                                        fileOld.delete();
                                        if (fileNew.renameTo(fileOld)) {
                                        }
                                    }
                                }
                                person.setPhotourl(request.getOldValue());
                            }
                            else if(!request.getOldValue().isEmpty() && request.getNewValue().isEmpty())
                            {
                                String[] oldValue = request.getOldValue().split("/");
                                File fileOld = new File(imagePath + oldValue[2]);
                                if (fileOld.exists()) {
                                    fileOld.delete();
                                }
                                person.setPhotourl(request.getNewValue());
                            }
                            else
                            {
                                person.setPhotourl(request.getNewValue());
                            }

                        }
                    }
                    else if ("Biographical Info".equals(request.getRefType())) {

                        if (request.getPropertyName().equals(PropertyName.BIO_NOTES.getCode())) {
                            person.getPersonBiographical().setBionotes(request.getNewValue());
                        }else if (request.getPropertyName().equals(PropertyName.BIRTH_PLACE.getCode())) {
                            person.getPersonBiographical().setBirthplace(request.getNewValue());
                        }else if (request.getPropertyName().equals(PropertyName.PROFESSION.getCode())) {
                            person.getPersonBiographical().setProfession(request.getNewValue());
                        }else if (request.getPropertyName().equals(PropertyName.COMPANY.getCode())) {
                            person.getPersonBiographical().setCompany(request.getNewValue());
                        }else if (request.getPropertyName().equals(PropertyName.INTEREST.getCode())) {
                            person.getPersonBiographical().setInterests(request.getNewValue());
                        }
                    }else if ("Contact Info".equals(request.getRefType())) {
                        //PersonContact personContact=personContactService.findPersonContactByPersonId(person.getId());
                        // person.setPersonContact(personContact);
                        if (request.getPropertyName().equals(PropertyName.EMAIL.getCode())) {
                            person.getPersonContact().setEmail(request.getNewValue());
                        }else if (request.getPropertyName().equals(PropertyName.WEBSITE.getCode())) {
                            person.getPersonContact().setWebsite(request.getNewValue());
                        }else if (request.getPropertyName().equals(PropertyName.HOME_TEL.getCode())) {
                            person.getPersonContact().setTel(request.getNewValue());
                        }else if (request.getPropertyName().equals(PropertyName.MOBILE.getCode())) {
                            person.getPersonContact().setMobile(request.getNewValue());
                        }

                    }

                }
            }
            personService.save(person);
            personBiographicalService.save(person.getPersonBiographical());
            personContactService.save(person.getPersonContact());
            userChangeRequestService.deleteUserChangeRequests(userChangeRequests);
            PersonDto persondto = personUtil.getPersonDto(person);
            return new ResponseEntity<>(persondto, HttpStatus.OK);
        }

        return new ResponseEntity<>("success", HttpStatus.OK);
    }


    @RequestMapping(value = "/changeRequestOneByOne", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> changeRequestOneByOne(@Param("nodeId") String nodeId, @Param("status") String status,@Param("changeRequestId") String changeRequestId) {
       // List<UserChangeRequest> userChangeRequests = userChangeRequestService.findAllChangeRequestForNode(nodeId);
        UserChangeRequest userChangeRequests = userChangeRequestService.findUserChangeRequestById(Long.parseLong(changeRequestId));

        if (userChangeRequests != null) {
            Person person = personService.findByNodeId(nodeId);
            // String imageName = person.getNodeid();
            //String path = imagePath;
            if ("reject".equals(status)) {
                if (userChangeRequests.getPropertyName().equals(PropertyName.PHOTO.getCode())){
                        if(!userChangeRequests.getNewValue().isEmpty()) {
                            String[] newValue = userChangeRequests.getNewValue().split("/");
                            File fileNew = new File(imagePath + newValue[2]);
                            if (fileNew.exists()) {
                                fileNew.delete();
                            }
                        }

                    }
                userChangeRequestService.deleteUserChangeRequests(userChangeRequests);
                return new ResponseEntity<>("success", HttpStatus.OK);
            } else if ("accept".equals(status)) {

                List<PersonBiographical> personsBiographicallist = new ArrayList<>();
                List<PersonContact> personContactslist =new ArrayList<>();
                try {
                    List<Object[]> personBiographical= personBiographicalService.findPersonBiographicalByPersonId(person.getId());
                    List<Object[]> personContact = personContactService.findPersonContactByPersonId(person.getId());
                    for(Object[] obj : personBiographical){

                        PersonBiographical bio=new PersonBiographical();
                        bio.setId(Long.parseLong(String.valueOf(obj[0])));
                        bio.setBionotes(String.valueOf(obj[1]));
                        bio.setBirthplace(String.valueOf(obj[2]));
                        bio.setCompany(String.valueOf(obj[3]));
                        bio.setInterests(String.valueOf(obj[4]));
                        bio.setProfession(String.valueOf(obj[5]));
                        personsBiographicallist.add(bio);
                    }
                    for(Object[] obj: personContact){

                        PersonContact pContact =new PersonContact();
                        pContact.setId(Long.parseLong(String.valueOf(obj[0])));
                        pContact.setEmail(String.valueOf(obj[1]));
                        pContact.setMobile(String.valueOf(obj[2]));
                        pContact.setTel(String.valueOf(obj[3]));
                        pContact.setWebsite(String.valueOf(obj[4]));
                        personContactslist.add(pContact);

                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
                person.setPersonBiographical(personsBiographicallist.get(0));
                person.setPersonContact(personContactslist.get(0));
                if (userChangeRequests !=null) {
                    if ("Person Basic Info".equals(userChangeRequests.getRefType())) {

                        if (userChangeRequests.getPropertyName().equals(PropertyName.FIRST_NAME.getCode())) {
                            person.setFirstName(userChangeRequests.getNewValue());
                        } else if (userChangeRequests.getPropertyName().equals(PropertyName.LAST_NAME.getCode())) {
                            person.setLastName(userChangeRequests.getNewValue());
                        } else if (userChangeRequests.getPropertyName().equals(PropertyName.BIRTH_YEAR.getCode())) {
                            person.setBirthYear(userChangeRequests.getNewValue());
                        } else if (userChangeRequests.getPropertyName().equals(PropertyName.DEATH_YEAR.getCode())) {
                            person.setDeathYear(userChangeRequests.getNewValue());
                        } else if (userChangeRequests.getPropertyName().equals(PropertyName.BIRTH_MONTH.getCode())) {
                            person.setBirthMonth(userChangeRequests.getNewValue());
                        } else if (userChangeRequests.getPropertyName().equals(PropertyName.DEATH_MONTH.getCode())) {
                            person.setDeathMonth(userChangeRequests.getNewValue());
                        } else if (userChangeRequests.getPropertyName().equals(PropertyName.BIRTH_DAY.getCode())) {
                            person.setBirthDay(userChangeRequests.getNewValue());
                        } else if (userChangeRequests.getPropertyName().equals(PropertyName.DEATH_DAY.getCode())) {
                            person.setDeathDay(userChangeRequests.getNewValue());
                        } else if (userChangeRequests.getPropertyName().equals(PropertyName.GENDER.getCode())) {
                            person.setGender(Person.Gender.valueOf(userChangeRequests.getNewValue()));
                        } else if (userChangeRequests.getPropertyName().equals(PropertyName.IS_LIVING.getCode())) {
                            person.setIsliving(Boolean.parseBoolean(userChangeRequests.getNewValue()));
                        } else if (userChangeRequests.getPropertyName().equals(PropertyName.PHOTO.getCode())) {
                            if(!userChangeRequests.getOldValue().isEmpty() && !userChangeRequests.getNewValue().isEmpty()) {
                                String[] newValue = userChangeRequests.getNewValue().split("/");
                                File fileNew = new File(imagePath+newValue[2]);
                                String[] oldValue = userChangeRequests.getOldValue().split("/");
                                File fileOld = new File(imagePath + oldValue[2]);
                                if (fileNew.exists()) {
                                    if (fileOld.exists()) {
                                        fileOld.delete();
                                        if (fileNew.renameTo(fileOld)) {
                                        }
                                    }
                                }
                                person.setPhotourl(userChangeRequests.getOldValue());
                            }
                            else if(!userChangeRequests.getOldValue().isEmpty() && userChangeRequests.getNewValue().isEmpty())
                            {
                                String[] oldValue = userChangeRequests.getOldValue().split("/");
                                File fileOld = new File(imagePath + oldValue[2]);
                                if (fileOld.exists()) {
                                    fileOld.delete();
                                }
                                person.setPhotourl(userChangeRequests.getNewValue());
                            }
                            else
                            {
                                person.setPhotourl(userChangeRequests.getNewValue());
                            }

                        }
                    }
                    else if ("Biographical Info".equals(userChangeRequests.getRefType())) {

                        if (userChangeRequests.getPropertyName().equals(PropertyName.BIO_NOTES.getCode())) {
                            person.getPersonBiographical().setBionotes(userChangeRequests.getNewValue());
                        }else if (userChangeRequests.getPropertyName().equals(PropertyName.BIRTH_PLACE.getCode())) {
                            person.getPersonBiographical().setBirthplace(userChangeRequests.getNewValue());
                        }else if (userChangeRequests.getPropertyName().equals(PropertyName.PROFESSION.getCode())) {
                            person.getPersonBiographical().setProfession(userChangeRequests.getNewValue());
                        }else if (userChangeRequests.getPropertyName().equals(PropertyName.COMPANY.getCode())) {
                            person.getPersonBiographical().setCompany(userChangeRequests.getNewValue());
                        }else if (userChangeRequests.getPropertyName().equals(PropertyName.INTEREST.getCode())) {
                            person.getPersonBiographical().setInterests(userChangeRequests.getNewValue());
                        }
                    }else if ("Contact Info".equals(userChangeRequests.getRefType())) {
                        //PersonContact personContact=personContactService.findPersonContactByPersonId(person.getId());
                        // person.setPersonContact(personContact);
                        if (userChangeRequests.getPropertyName().equals(PropertyName.EMAIL.getCode())) {
                            person.getPersonContact().setEmail(userChangeRequests.getNewValue());
                        }else if (userChangeRequests.getPropertyName().equals(PropertyName.WEBSITE.getCode())) {
                            person.getPersonContact().setWebsite(userChangeRequests.getNewValue());
                        }else if (userChangeRequests.getPropertyName().equals(PropertyName.HOME_TEL.getCode())) {
                            person.getPersonContact().setTel(userChangeRequests.getNewValue());
                        }else if (userChangeRequests.getPropertyName().equals(PropertyName.MOBILE.getCode())) {
                            person.getPersonContact().setMobile(userChangeRequests.getNewValue());
                        }

                    }

                }
            }
            personService.save(person);
            personBiographicalService.save(person.getPersonBiographical());
            personContactService.save(person.getPersonContact());
            userChangeRequestService.deleteUserChangeRequests(userChangeRequests);
            PersonDto persondto = personUtil.getPersonDto(person);
            return new ResponseEntity<>(persondto, HttpStatus.OK);
        }

        return new ResponseEntity<>("success", HttpStatus.OK);
    }
}
