package com.nisum.familyTree.model;

import javax.persistence.*;

/**
 * Created by msabir on 8/29/2018.
 */
@Entity
@Table(name = "log_entry")
public class LogEntry extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private long id;
    private String description;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
