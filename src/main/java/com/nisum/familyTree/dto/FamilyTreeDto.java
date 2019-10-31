package com.nisum.familyTree.dto;

import java.util.HashSet;
import java.util.Set;

/**
 * Created by msabir on 7/11/2018.
 */
public class FamilyTreeDto {

    private Long id;
    private String name;
    private String desc;
    private Long userId;
    private String createdBy;
    private String lastModifiedBy;
    private Set<PersonDto> persons= new HashSet<PersonDto>();
    private Set<PersonRelationDto> relations= new HashSet<PersonRelationDto>();
    private Set<UserChangeRequestDto> changes= new HashSet<UserChangeRequestDto>();

    public Set<UserPreferenceDto> getPreference() {
        return preference;
    }

    public void setPreference(Set<UserPreferenceDto> preference) {
        this.preference = preference;
    }

    private Set<UserPreferenceDto> preference = new HashSet<UserPreferenceDto>();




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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Set<PersonDto> getPersons() {
        return persons;
    }

    public void setPersons(Set<PersonDto> persons) {
        this.persons = persons;
    }

    public Set<PersonRelationDto> getRelations() {
        return relations;
    }

    public void setRelations(Set<PersonRelationDto> relations) {
        this.relations = relations;
    }

    public Set<UserChangeRequestDto> getChanges() {
        return changes;
    }

    public void setChanges(Set<UserChangeRequestDto> changes) {
        this.changes = changes;
    }
}
