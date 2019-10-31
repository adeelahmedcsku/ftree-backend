package com.nisum.familyTree.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;


@Configuration
public class EmailConfig{

    private String from;
    private String support;
    private String fromName;
    private String webSiteLink;

    @Value("${email.from}")
    public void setFromEmail(String from) {
        this.from = from;
    }

    @Value("${email.support}")
    public void setSupport(String support) {
        this.support = support;
    }

    @Value("${email.from.name}")
    public void setFromName(String fromName) {
        this.fromName = fromName;
    }

    @Value("${websitelink}")
    public void setWebSiteLink(String webSiteLink) {
        this.webSiteLink = webSiteLink;
    }

    public String getFrom() {
        return from;
    }

    public String getSupport() {
        return support;
    }

    public String getFromName() {
        return fromName;
    }

    public String getWebSiteLink() {
        return webSiteLink;
    }
}