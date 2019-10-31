package com.nisum.familyTree.dto;

/**
 * Created by msabir on 7/11/2018.
 */

public class PersonContactDto {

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
    private String createdBy;
    private String lastModifiedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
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

    public String getPhotosite() {
        return photosite;
    }

    public void setPhotosite(String photosite) {
        this.photosite = photosite;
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
}
