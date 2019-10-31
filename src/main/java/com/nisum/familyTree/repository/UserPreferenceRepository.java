package com.nisum.familyTree.repository;


import com.nisum.familyTree.model.User;
import com.nisum.familyTree.model.UserActivityLog;
import com.nisum.familyTree.model.UserPreference;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Repository("userPreferenceRepository")
public interface UserPreferenceRepository  extends CrudRepository<UserPreference, Long> {
    @Query("SELECT u from UserPreference u where u.user.id =?1 ")
    List<UserPreference> findAllUserPreferenceByUserId(long userId);

  /*  @Query("Delete from UserPreference where user_id =?1")
    int deleteByUserId(long userId);*/


    @Modifying
    @Query("delete from UserPreference l where l.user.id =:#{#user.id}")
    void deleteByUser(@Param("user") User user);

}
