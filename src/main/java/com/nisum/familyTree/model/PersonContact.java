package com.nisum.familyTree.model;

import javax.persistence.*;

/**
 * Created by msabir on 7/11/2018.
 */
@Entity
@Table(name = "person_contact")
public class PersonContact extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Long id;
    private String email;
    private String mobile;
    private String website;
    private String tel;
    private String address;
    private String blog;
    private String photosite;
    private String skpe;
    private String other;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }


    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBlog() {
        return blog;
    }

    public void setBlog(String blog) {
        this.blog = blog;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getSkpe() {
        return skpe;
    }

    public void setSkpe(String skpe) {
        this.skpe = skpe;
    }

    public String getOther() {
        return other;
    }

    public void setOther(String other) {
        this.other = other;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getPhotosite() {
        return photosite;
    }

    public void setPhotosite(String photosite) {
        this.photosite = photosite;
    }
}
