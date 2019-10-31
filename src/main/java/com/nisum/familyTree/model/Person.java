package com.nisum.familyTree.model;

/**
 * Created by msabir on 7/10/2018.
 */

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;
import java.util.Set;

/*@NamedStoredProcedureQueries({
        @NamedStoredProcedureQuery(
                name = "SP_GetPersons",
                procedureName = "SP_GetPersons",
                resultClasses = { Person.class },
                parameters = {
                        @StoredProcedureParameter(
                                name = "familyTreeId",
                                type = Integer.class,
                                mode = ParameterMode.IN) })
})*/
@Entity
@Table(name = "person")

public class Person extends AuditableEntity  implements Comparable<Person>{
    public static enum Gender {
        male,
        female;
    }
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Long id;
    private String firstName;
    private String lastName;
    private String birthYear;
    private String birthMonth;
    private String birthDay;
    private String deathYear;
    private String deathMonth;
    private String deathDay;
    private boolean isApproved;
    private boolean isliving;
    private String tpost;
    private String lpost;
    private String photourl;
    private String nodeid;
//    @OneToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "father_id")
//    private Person father;
//
//    @OneToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "mother_id")
//    private Person mother;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "family_tree_id", nullable = false)
    private FamilyTree familyTree;

//    @OneToMany(mappedBy = "person", fetch = FetchType.EAGER)
//    Set<PersonRelation> personRelations ;
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @OneToOne(fetch = FetchType.LAZY )
    @JoinColumn(name = "person_contact_id"  )
    private PersonContact personContact;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "person_biographical_id")
    private PersonBiographical personBiographical;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_address_id")
    private PersonAddress personAddress;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;


    @Transient
    public String getName() {
        return this.lastName + " " + this.firstName;
    }


//    public boolean hasFather(){
//        if(father == null)
//            return false;
//        return true;
//    }
//    public boolean hasMother(){
//        if(mother == null)
//            return false;
//        return true;
//    }
//    public Person getFather() {
//        return father;
//    }
//    public void setFather(Person father) {
//        this.father = father;
//    }
//
//    public Person getMother() {
//        return mother;
//    }
//    public void setMother(Person mother) {
//        this.mother = mother;
//    }


    public boolean isIsliving() {
        return isliving;
    }

    public void setIsliving(boolean isliving) {
        this.isliving = isliving;
    }

    public int compareTo(Person p) {
        return getName().compareTo(getName());
    }

    public boolean isApproved() {
        return isApproved;
    }

    public void setApproved(boolean approved) {
        isApproved = approved;
    }

//    public Set<PersonRelation> getPersonRelations() {
//        return personRelations;
//    }
//
//    public void setPersonRelations(Set<PersonRelation> personRelations) {
//        this.personRelations = personRelations;
//    }

    public FamilyTree getFamilyTree() {
        return familyTree;
    }

    public void setFamilyTree(FamilyTree familyTree) {
        this.familyTree = familyTree;
    }

    public PersonContact getPersonContact() {
        return personContact;
    }

    public void setPersonContact(PersonContact personContact) {
        this.personContact = personContact;
    }

    public PersonBiographical getPersonBiographical() {
        return personBiographical;
    }

    public void setPersonBiographical(PersonBiographical personBiographical) {
        this.personBiographical = personBiographical;
    }

    public PersonAddress getPersonAddress() {
        return personAddress;
    }

    public void setPersonAddress(PersonAddress personAddress) {
        this.personAddress = personAddress;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(String birthYear) {
        this.birthYear = birthYear;
    }

    public String getBirthMonth() {
        return birthMonth;
    }

    public void setBirthMonth(String birthMonth) {
        this.birthMonth = birthMonth;
    }

    public String getBirthDay() {
        return birthDay;
    }

    public void setBirthDay(String birthDay) {
        this.birthDay = birthDay;
    }

    public String getDeathYear() {
        return deathYear;
    }

    public void setDeathYear(String deathYear) {
        this.deathYear = deathYear;
    }

    public String getDeathMonth() {
        return deathMonth;
    }

    public void setDeathMonth(String deathMonth) {
        this.deathMonth = deathMonth;
    }

    public String getDeathDay() {
        return deathDay;
    }

    public void setDeathDay(String deathDay) {
        this.deathDay = deathDay;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }


    public String getTpost() {
        return tpost;
    }

    public void setTpost(String tpost) {
        this.tpost = tpost;
    }

    public String getLpost() {
        return lpost;
    }

    public void setLpost(String lpost) {
        this.lpost = lpost;
    }

    public String getPhotourl() {
        return photourl;
    }

    public void setPhotourl(String photourl) {
        this.photourl = photourl;
    }

    public String getNodeid() {
        return nodeid;
    }

    public void setNodeid(String nodeid) {
        this.nodeid = nodeid;
    }
}
