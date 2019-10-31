package com.nisum.familyTree.controller;

import com.nisum.familyTree.dto.EmailDto;
import com.nisum.familyTree.dto.FeedBackDto;

import com.nisum.familyTree.model.SupportEmail;
import com.nisum.familyTree.model.User;
import com.nisum.familyTree.service.EmailService;
import com.nisum.familyTree.service.SupportEmailService;

import com.nisum.familyTree.service.UserService;
import com.nisum.familyTree.util.EmailUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/feedback")
public class FeedBackController  {
    private UserService userService;
    private EmailService emailService;
    private EmailUtil emailUtil;
    private SupportEmailService supportEmailService;

    @Autowired
    public FeedBackController(EmailService emailService,EmailUtil emailUtil,UserService userService,SupportEmailService supportEmailService) {
    this.emailService=emailService;
    this.emailUtil=emailUtil;
    this.userService=userService;
    this.supportEmailService=supportEmailService;
    }

    @RequestMapping(value = "/emailFeedBack", method = RequestMethod.POST)
    public FeedBackDto sendFeedBack(@RequestBody FeedBackDto feedBackDto) {
        User user=userService.findOne(feedBackDto.getUserId());
        User adminUser=userService.findAdminUser();
        final StringBuilder subject=new StringBuilder(user.getFirstName()+" " + user.getLastName() + " " + "raised a ticket in family tree website.");
        SupportEmail support=supportEmailService.findFirstByOrderByIdAsc();
        String html="<p>Browser name : "+ feedBackDto.getBrowserInfo().getName() +"</p><p>Browser version : "+ feedBackDto.getBrowserInfo().getVersion() +"</p><p>Browser OS : "+ feedBackDto.getBrowserInfo().getOs() +"</p><h3><bold>Bug Reported By</bold></h3><h4>Username: "+user.getUserName()+"</h4><h4>Email: "+user.getEmail()+"</h4><br/><h3><bold>Bug Details</bold></h3>";
        new Thread(() -> {
            //Do whatever

            EmailDto emailDto = emailUtil.prepareFeedBackEmail(support.getCc(),support.getTo(), subject.toString(),html+feedBackDto.getHtmlTemplate());
            emailService.prepareAndSendFeedBack(emailDto);

        }).start();
        return feedBackDto;
    }
}
