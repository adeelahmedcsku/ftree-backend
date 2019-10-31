package com.nisum.familyTree.repository;

import com.nisum.familyTree.model.User;
import com.nisum.familyTree.model.UserActivityLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * Created by msabir on 7/26/2018.
 */

@Repository("userActivityLogRepository")
public interface UserActivityLogRepository extends CrudRepository<UserActivityLog, Long> {

    @Query("SELECT u from UserActivityLog u order by u.createdDate desc")
    List<UserActivityLog> findAllUserActivityLog();

    @Query("SELECT u from UserActivityLog u where ((?1 is null or ?2 is null) or (DATE(u.logDate) between DATE(?1) and DATE(?2))) and (u.newValue like %?3% or u.oldValue like %?3% or u.description  like %?3% or u.propertyName like %?3% or u.action like %?3% or u.user.firstName like %?3% ) order by u.createdDate desc")
    List<UserActivityLog>filterDate(@Param("fromDate") String fromDate, @Param("toDate") String toDate,@Param("search") String search);


    @Query("SELECT u from UserActivityLog u where ((?1 is null or ?2 is null) or (DATE(u.logDate) between DATE(?1) and DATE(?2))) and (u.newValue like %?3% or u.oldValue like %?3% or u.description  like %?3% or u.propertyName like %?3% or u.action like %?3% or CONCAT(u.user.firstName, ' ', u.user.lastName)  like %?3%) order by u.createdDate desc")
    Page<UserActivityLog> getActivityLogPaging(@Param("fromDate") String fromDate, @Param("toDate") String toDate, @Param("search") String search , Pageable pageable);



    @Modifying
    @Query("delete from UserActivityLog u where u.user.id =:#{#user.id}")
    void deleteByUser(@Param("user") User user);
}