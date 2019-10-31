package com.nisum.familyTree.service;

import com.nisum.familyTree.model.UserChangeRequest;
import com.nisum.familyTree.repository.UserChangeRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("userChangeRequestService")
public class UserChangeRequestService {

    @Autowired
    private UserChangeRequestRepository userChangeRequestRepository;


    public UserChangeRequestService(UserChangeRequestRepository userChangeRequestRepository) {
        this.userChangeRequestRepository = userChangeRequestRepository;
    }

    public List<UserChangeRequest> findAllChangeRequestForNode(String nodeid){
      return userChangeRequestRepository.findUserChangeRequestByNodeid(nodeid);
    }

    public void deleteUserChangeRequests(List<UserChangeRequest> requests){
        userChangeRequestRepository.delete(requests);
    }


    public UserChangeRequest findUserChangeRequestById(long id){
      return  userChangeRequestRepository.findOne(id);
    }

    public void deleteUserChangeRequests(UserChangeRequest requests){
        userChangeRequestRepository.delete(requests);
    }
}
