package com.nisum.familyTree.dto;

public class InviteLinkDto {

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getExtraMsg() {
        return extraMsg;
    }

    public void setExtraMsg(String extraMsg) {
        this.extraMsg = extraMsg;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String txtLink) {
        this.link = txtLink;
    }

    private String email;
    private String extraMsg;
    private String username;
    private String to;
    private String link;

}
