package com.nisum.familyTree.dto;

import org.thymeleaf.context.Context;

/**
 * Created by msabir on 11/20/2018.
 */
public class EmailDto {

    private String toEmailAddress;
    private String fromEmailAddress;
    private String subject;
    private String mailTemplate;
    private Context context;
    private String fromName;
    private String cc;

    public String getCc() {
        return cc;
    }

    public void setCc(String cc) {
        this.cc = cc;
    }

    public EmailDto(){

    }

    public EmailDto(String toEmailAddress, String fromEmailAddress, String subject, String fromName, String mailTemplate, Context context) {
        this.toEmailAddress = toEmailAddress;
        this.fromEmailAddress = fromEmailAddress;
        this.subject = subject;
        this.mailTemplate = mailTemplate;
        this.context = context;
        this.fromName=fromName;
    }



    public String getToEmailAddress() {
        return toEmailAddress;
    }

    public void setToEmailAddress(String toEmailAddress) {
        this.toEmailAddress = toEmailAddress;
    }

    public String getFromEmailAddress() {
        return fromEmailAddress;
    }

    public void setFromEmailAddress(String fromEmailAddress) {
        this.fromEmailAddress = fromEmailAddress;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMailTemplate() {
        return mailTemplate;
    }

    public void setMailTemplate(String mailTemplate) {
        this.mailTemplate = mailTemplate;
    }

    public Context getContext() {
        return context;
    }

    public void setContext(Context context) {
        this.context = context;
    }
    public String getFromName() {
        return fromName;
    }

    public void setFromName(String fromName) {
        this.fromName = fromName;
    }

}
