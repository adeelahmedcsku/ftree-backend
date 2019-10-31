package com.nisum.familyTree.model;

import javax.persistence.*;

/**
 * Created by msabir on 7/10/2018.
 */
@Entity
@Table(name = "person_relationship")
public class PersonRelation extends AuditableEntity {

    public static enum PartnerRelationType {
        CHILD,
        DIVORCED,
        SEPARATED,
        BROTHER,
        SISTER,
        COUSIN,
        FATHER,
        PARTNER;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "partner_id", nullable = false)
    private Person partner;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "family_tree_id", nullable = false)
    private FamilyTree familyTree;

    @Enumerated(EnumType.STRING)
    private PartnerRelationType partnerRelationType;

    private boolean isApproved;
    private String source;
    private String dest;
    private String sourcepos;
    private String destpos;


    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Person getPartner() {
        return partner;
    }

    public void setPartner(Person partner) {
        this.partner = partner;
    }

    public boolean isApproved() {
        return isApproved;
    }

    public void setApproved(boolean approved) {
        isApproved = approved;
    }

    public FamilyTree getFamilyTree() {
        return familyTree;
    }

    public void setFamilyTree(FamilyTree familyTree) {
        this.familyTree = familyTree;
    }

    public PartnerRelationType getPartnerRelationType() {
        return partnerRelationType;
    }

    public void setPartnerRelationType(PartnerRelationType partnerRelationType) {
        this.partnerRelationType = partnerRelationType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}
