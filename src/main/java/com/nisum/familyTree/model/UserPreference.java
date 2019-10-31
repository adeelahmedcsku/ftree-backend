package com.nisum.familyTree.model;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * Created by adeelahmed on 09/10/2018.
 */
@Entity
@Table(name = "user_preference")
public class UserPreference extends AuditableEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "KEY_NAME")
    private String keyName;

    @Column(name = "VALUE")
    private String value;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getKeyName() {
        return keyName;
    }

    public void setKeyName(String keyName) {
        this.keyName = keyName;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

}
