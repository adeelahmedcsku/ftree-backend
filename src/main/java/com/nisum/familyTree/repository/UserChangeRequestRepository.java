package com.nisum.familyTree.repository;

import com.nisum.familyTree.model.UserChangeRequest;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Created by msabir on 7/26/2018.
 */

@Repository("userChangeRequestRepository")
public interface UserChangeRequestRepository extends CrudRepository<UserChangeRequest, Long> {

    List<UserChangeRequest> findUserChangeRequestByNodeid(String nodeid);
    List<UserChangeRequest> findUserChangeRequestByUser_id(Long user_id);
}