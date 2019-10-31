package com.nisum.familyTree.model;


import javax.persistence.*;

@Entity
@Table(name = "support_email")
public class SupportEmail extends AuditableEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Long id;

    @Column(name = "to")
    private String to;

    @Column(name = "cc")
    private String cc;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getCc() {
        return cc;
    }

    public void setCc(String cc) {
        this.cc = cc;
    }
}
