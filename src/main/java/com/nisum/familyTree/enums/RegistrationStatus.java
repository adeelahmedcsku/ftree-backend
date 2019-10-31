package com.nisum.familyTree.enums;

/**
 * Created by msabir on 7/18/2018.
 */
public enum RegistrationStatus {

    ENABLED("ENABLED", "Enabled"),
    PENDING_APPROVAL("PENDING_APPROVAL", "Pending Approval"),
    DISABLED("DISABLED", "Disabled");

    private String code;
    private String title;

    RegistrationStatus(String code, String title) {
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
