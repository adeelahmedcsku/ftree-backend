package com.nisum.familyTree.dto;

/**
 * Created by msabir on 7/10/2018.
 */

public class PersonRelationDto  {

    private Long relationId;
    private Long personId;
    private Long partnerId;
    private Long familyTreeId;
    private String relation;



    private boolean isApproved = false;
    private boolean isdeleted = false;
    private String source;
    private String dest;
    private String sourcepos;
    private String destpos;
    private String sname;
    private String dname;
    private String createdBy;
    private String lastModifiedBy;

    public Long getPersonId() {
        return personId;
    }

    public void setPersonId(Long personId) {
        this.personId = personId;
    }

    public Long getPartnerId() {
        return partnerId;
    }

    public void setPartnerId(Long partnerId) {
        this.partnerId = partnerId;
    }

    public Long getFamilyTreeId() {
        return familyTreeId;
    }

    public void setFamilyTreeId(Long familyTreeId) {
        this.familyTreeId = familyTreeId;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }

    public boolean isIsApproved() {
        return isApproved;
    }

    public void setIsApproved(boolean approved) {
        isApproved = approved;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDest() {
        return dest;
    }

    public void setDest(String dest) {
        this.dest = dest;
    }

    public String getSourcepos() {
        return sourcepos;
    }

    public void setSourcepos(String sourcepos) {
        this.sourcepos = sourcepos;
    }

    public String getDestpos() {
        return destpos;
    }

    public void setDestpos(String destpos) {
        this.destpos = destpos;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    public Long getRelationId() {
        return relationId;
    }

    public void setRelationId(Long relationId) {
        this.relationId = relationId;
    }

    public boolean isIsdeleted() {
        return isdeleted;
    }

    public void setIsdeleted(boolean isdeleted) {
        this.isdeleted = isdeleted;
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
    public boolean isApproved() {
        return isApproved;
    }
}
