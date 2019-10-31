package com.nisum.familyTree.service;



import com.nisum.familyTree.model.SupportEmail;
import com.nisum.familyTree.repository.SupportEmailRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service("supportEmailService")
public class SupportEmailService {

    SupportEmailRepository supportEmailRepository;

    @Autowired
    public SupportEmailService(SupportEmailRepository supportEmailRepository) {
        this.supportEmailRepository = supportEmailRepository;
    }


    public SupportEmail findFirstByOrderByIdAsc()
    {
        return supportEmailRepository.findFirstByOrderByIdAsc();
    }
}
