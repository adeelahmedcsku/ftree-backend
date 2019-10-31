package com.nisum.familyTree.service;

import com.nisum.familyTree.model.UserActivityLog;
import com.nisum.familyTree.repository.UserActivityLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service("userActivityLogService")
public class UserActivityLogService {

    @Autowired
    private UserActivityLogRepository userActivityLogRepository;


    public UserActivityLogService(UserActivityLogRepository userActivityLogRepository) {
        this.userActivityLogRepository = userActivityLogRepository;
    }

    public List<UserActivityLog> findAllUserActivityLogs(){
      return userActivityLogRepository.findAllUserActivityLog();
    }

    public List<UserActivityLog> filterDate(String fromDate, String toDate,String search){
        return userActivityLogRepository.filterDate(fromDate,toDate,search);
    }

    public Page<UserActivityLog> getActivityLogPaging(String fromDate, String toDate, String search, int page, int sizePerPage){
        Pageable pageReq = new PageRequest(page,sizePerPage);
        return userActivityLogRepository.getActivityLogPaging(fromDate,toDate,search,pageReq);
    }

}
