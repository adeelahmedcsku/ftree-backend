package com.nisum.familyTree.service;

import com.nisum.familyTree.model.User;
import com.nisum.familyTree.model.UserPreference;
import com.nisum.familyTree.repository.UserPreferenceRepository;
import com.nisum.familyTree.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("userPreferenceService")
public class UserPreferenceService {
    UserPreferenceRepository userPreferenceRepository;

    @Autowired
    public UserPreferenceService(UserPreferenceRepository userPreferenceRepository) {
        this.userPreferenceRepository = userPreferenceRepository;
    }

    public void saveUserPreferenceList(List<UserPreference> userPrefernces) {
        userPreferenceRepository.save(userPrefernces);
    }

    public List<UserPreference> findAllUserPreferenceByUserId(long userId){
        return userPreferenceRepository.findAllUserPreferenceByUserId(userId);
    }

    public void Delete(User user){
         userPreferenceRepository.deleteByUser(user);
    }


}
