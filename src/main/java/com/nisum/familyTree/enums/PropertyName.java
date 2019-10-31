package com.nisum.familyTree.enums;

/**
 * Created by msabir on 7/17/2018.
 */
public enum PropertyName {

    FAMILY_TREE("FAMILY_TREE","Family Tree"),
    LAST_NAME("LAST_NAME","Last Name"),
    FIRST_NAME("FIRST_NAME","First Name"),
    TOP_POSITION("TOP_POSITION","Top position"),
    LEFT_POSITION("LEFT_POSITION","Left position"),
    GENDER("GENDER","Gender"),
    IS_LIVING("IS_LIVING","Is living"),
    IS_APPROVED("IS_APPROVED","Is approve"),
    PHOTO("PHOTO","Photo"),
    BIRTH_DAY("BIRTH_DAY","Birth day"),
    BIRTH_MONTH("BIRTH_MONTH","Birth month"),
    BIRTH_YEAR("BIRTH_YEAR","Birth Year"),
    DEATH_DAY("DEATH_DAY","Death day"),
    DEATH_MONTH("DEATH_MONTH","Death month"),
    DEATH_YEAR("DEATH_YEAR","Death Year"),
    BIO_NOTES("BIO_NOTES","BIO_NOTES"),
    BIRTH_PLACE("BIRTH_PLACE","Birth place"),
    PROFESSION("PROFESSION","Profession"),
    COMPANY("COMPANY","Company"),
    INTEREST("INTEREST","Interest"),
    EMAIL("EMAIL","Email"),
    WEBSITE("WEBSITE","Website"),
    HOME_TEL("HOME_TEL","Home Telephone Number"),
    MOBILE("MOBILE","Mobile Number");


    private String code;
    private String title;

    PropertyName(String code, String title) {
        this.code = code;
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }
}
