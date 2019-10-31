package com.nisum.familyTree.dto;

import com.nisum.familyTree.model.AuditableEntity;

public class PersonDtoTest extends AuditableEntity {

    private Long id;


    private String fname;
    private String sname;



    private String birthYear;
    private String birthMonth;
    private String birthDay;
    private String deathYear;
    private String deathMonth;
    private String deathDay;
    private boolean isApproved;
    private String nodeid;
    private String tpost;
    private String lpost;
    private boolean isliving;
    private String gender;
    private String photourl;

    private Long userId;
    private Long familyTreeId;
    private Long personAddressId;
    private Long personBiographicalId;
    private Long personContactId;

    private String createdBy;

    public PersonDtoTest(){

    }

    public boolean isApproved() {
        return isApproved;
    }

    public void setApproved(boolean approved) {
        isApproved = approved;
    }

    @Override
    public String getCreatedBy() {
        return createdBy;
    }

    @Override
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

   /* public PersonDtoTest(Long id, String firstName, String lastName, String birthYear, String birthMonth, String birthDay, String deathYear, String deathMonth, String deathDay, boolean isApproved, String nodeid, String tpost, String lpost, boolean isliving, String gender, String photourl, Long userId, Long familyTreeId, Long person_address_id, Long person_biographical_id, Long person_contact_id) {
        this.id = id;

        this.birthYear = birthYear;
        this.birthMonth = birthMonth;
        this.birthDay = birthDay;
        this.deathYear = deathYear;
        this.deathMonth = deathMonth;
        this.deathDay = deathDay;
        this.isApproved = isApproved;
        this.nodeid = nodeid;
        this.tpost = tpost;
        this.lpost = lpost;
        this.isliving = isliving;
        this.gender = gender;
        this.photourl = photourl;
        this.userId = userId;
        this.familyTreeId = familyTreeId;
        this.person_address_id = person_address_id;
        this.person_biographical_id = person_biographical_id;
        this.person_contact_id = person_contact_id;
    }*/
   public String getFname() {
       return fname;
   }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public boolean isIsApproved() {
        return isApproved;
    }

    public void setIsApproved(boolean isApproved) {
        this.isApproved = isApproved;
    }

    public String getNodeid() {
        return nodeid;
    }

    public void setNodeid(String nodeid) {
        this.nodeid = nodeid;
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

    public boolean isIsliving() {
        return isliving;
    }

    public void setIsliving(boolean isliving) {
        this.isliving = isliving;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhotourl() {
        return photourl;
    }

    public void setPhotourl(String photourl) {
        this.photourl = photourl;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getFamilyTreeId() {
        return familyTreeId;
    }

    public void setFamilyTreeId(Long familyTreeId) {
        this.familyTreeId = familyTreeId;
    }

    public Long getPersonAddressId() {
        return personAddressId;
    }

    public void setPersonAddressId(Long personAddressId) {
        this.personAddressId = personAddressId;
    }

    public Long getPersonBiographicalId() {
        return personBiographicalId;
    }

    public void setPersonBiographicalId(Long personBiographicalId) {
        this.personBiographicalId = personBiographicalId;
    }

    public Long getPersonContactId() {
        return personContactId;
    }

    public void setPersonContactId(Long personContactId) {
        this.personContactId = personContactId;
    }
}
