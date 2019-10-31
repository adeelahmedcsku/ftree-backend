package com.nisum.familyTree.util;

import com.nisum.familyTree.configuration.EmailConfig;
import com.nisum.familyTree.dto.EmailDto;
import com.nisum.familyTree.dto.InviteLinkDto;
import com.nisum.familyTree.model.User;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Component
public class EmailUtil {

    @Autowired
    private TemplateEngine templateEngine;
    @Autowired
    private EmailConfig emailConfig;

    public String generateRandom(int length) {
        boolean useLetters = true;
        boolean useNumbers = true;
        return RandomStringUtils.random(length, useLetters, useNumbers);
    }

    public String build(String mailTemplate, Context context) {
        return templateEngine.process(mailTemplate, context);
    }


    public EmailDto prepareUserApproveOrDisableddEmail(String userName,String userEmailAddress,String subject,boolean registrationStatus){
        EmailDto emailDto = new EmailDto();
        //String subject = "User has been Approved by Administrator.";
        emailDto.setSubject(subject);
        emailDto.setToEmailAddress(userEmailAddress);
        emailDto.setFromEmailAddress(emailConfig.getFrom());
        emailDto.setFromName(emailConfig.getFromName());
        if(registrationStatus)
            emailDto.setMailTemplate("userDisabledMailTemplate");
        else
            emailDto.setMailTemplate("userApprovedMailTemplate");

        Context context = new Context();
        context.setVariable("userName",userName);
        context.setVariable("adminEmail",emailConfig.getFrom());
        context.setVariable("webSiteLink",emailConfig.getWebSiteLink());
        emailDto.setContext(context);
        return emailDto;
    }

    public EmailDto prepareToAdminRegisterEmail(User userAdmin,User userInfo,String subject){
        EmailDto emailDto = new EmailDto();
       // String subject = "New User Approval Pending.";
        emailDto.setSubject(subject);
        emailDto.setToEmailAddress(userAdmin.getEmail());
        emailDto.setFromEmailAddress(emailConfig.getSupport());
        emailDto.setFromName(emailConfig.getFromName());
        emailDto.setMailTemplate("registerToAdminMailTemplate");
        Context context = new Context();
        context.setVariable("fullName",userInfo.getFirstName()+" "+userInfo.getLastName());
        context.setVariable("email",userInfo.getEmail());
        context.setVariable("city",userInfo.getCity());
        context.setVariable("state",userInfo.getState());
        context.setVariable("country",userInfo.getCountry());
        context.setVariable("address",userInfo.getAddress_line1()+" "+ userInfo.getAddress_line2() );
        context.setVariable("phoneNumber",userInfo.getPhoneNumber());
        context.setVariable("webSiteLink",emailConfig.getWebSiteLink());
        emailDto.setContext(context);
        return emailDto;
    }

    public EmailDto prepareToUserRegisterEmail(User userInfo,String subject){
        EmailDto emailDto = new EmailDto();
        // String subject = "New User Approval Pending.";
        emailDto.setSubject(subject);
        emailDto.setToEmailAddress(userInfo.getEmail());
        emailDto.setFromEmailAddress(emailConfig.getSupport());
        emailDto.setFromName(emailConfig.getFromName());
        emailDto.setMailTemplate("userRegisterNotifyMailTemplate");
        Context context = new Context();
        context.setVariable("fullName",userInfo.getFirstName()+" "+userInfo.getLastName());
        context.setVariable("webSiteLink",emailConfig.getWebSiteLink());
        emailDto.setContext(context);
        return emailDto;
    }

    public EmailDto prepareToUserDeleteRegisterEmail(String userName,String email,String subject){
        EmailDto emailDto = new EmailDto();
        // String subject = "New User Approval Pending.";
        emailDto.setSubject(subject);
        emailDto.setToEmailAddress(email);
        emailDto.setFromEmailAddress(emailConfig.getSupport());
        emailDto.setFromName(emailConfig.getFromName());
        emailDto.setMailTemplate("userDeleteMailTemplate");
        Context context = new Context();
        context.setVariable("userName",userName);
        context.setVariable("webSiteLink",emailConfig.getWebSiteLink());
        emailDto.setContext(context);
        return emailDto;
    }

    public EmailDto prepareToInviteLinkEmail(InviteLinkDto inviteLinkDto, String subject){
        EmailDto emailDto = new EmailDto();
        // String subject = "New User Approval Pending.";
        emailDto.setSubject(subject);
        emailDto.setToEmailAddress(inviteLinkDto.getEmail());
        emailDto.setFromEmailAddress(emailConfig.getFrom());
        emailDto.setFromName(emailConfig.getFromName());
        emailDto.setMailTemplate("userInviteMailTemplate");
        Context context = new Context();

        context.setVariable("inviterUser",inviteLinkDto.getUsername());
        context.setVariable("inviterMessage",inviteLinkDto.getExtraMsg());
        context.setVariable("inviteLink",inviteLinkDto.getLink());
        context.setVariable("webSiteLink",emailConfig.getWebSiteLink());
        emailDto.setContext(context);
        return emailDto;
    }

    public EmailDto prepareResetPasswordEmail(String password,String toEmail, String subject,String userName){
        EmailDto emailDto = new EmailDto();

        emailDto.setSubject(subject);
        emailDto.setToEmailAddress(toEmail);
        emailDto.setFromEmailAddress(emailConfig.getFrom());
        emailDto.setFromName(emailConfig.getFromName());
        emailDto.setMailTemplate("resetPasswordMailTemplate");
        Context context = new Context();
        context.setVariable("userName",userName);
        context.setVariable("password",password);
        context.setVariable("webSiteLink",emailConfig.getWebSiteLink());
        emailDto.setContext(context);
        return emailDto;
    }

    public EmailDto prepareFeedBackEmail(String cc,String userEmailAddress,String subject,String emailTemplate){
        EmailDto emailDto = new EmailDto();
        emailDto.setSubject(subject);
        emailDto.setCc(cc);
        emailDto.setToEmailAddress(userEmailAddress);
        emailDto.setFromEmailAddress(emailConfig.getSupport());
        emailDto.setFromName("Support Family Tree");
        emailDto.setMailTemplate(emailTemplate);
         return emailDto;
    }
}