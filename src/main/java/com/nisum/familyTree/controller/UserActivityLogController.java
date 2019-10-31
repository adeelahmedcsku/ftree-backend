package com.nisum.familyTree.controller;


import com.nisum.familyTree.dto.SearchDto;
import com.nisum.familyTree.dto.UserActivityLogDto;
import com.nisum.familyTree.model.UserActivityLog;
import com.nisum.familyTree.service.UserActivityLogService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.text.DateFormat;
import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("logs")
public class UserActivityLogController {
    private ModelMapper modelMapper;
    private UserActivityLogService userActivityLogService;
    @Autowired
    public UserActivityLogController(ModelMapper modelMapper, UserActivityLogService userActivityLogService) {
       this.userActivityLogService = userActivityLogService;
       this.modelMapper = modelMapper;
    }

    @RequestMapping(value = "/getActivityLoglist", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getActivityLoglist(@RequestBody SearchDto search) {

        //String fromdate = search.getFromDate()==null? null: search.getFromDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().toString();
        //String todate = search.getToDate()==null? null: search.getToDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().toString();
       // List<UserActivityLog> lstUserActivityLog= userActivityLogService.searchAll(search.getSearch());
        List<UserActivityLog> lstUserActivityLog= userActivityLogService.filterDate(search.getFromDate(),search.getToDate(),search.getSearch());
        List<UserActivityLogDto> lstUserActivityLogDtos=new ArrayList<UserActivityLogDto>();

        for(UserActivityLog log:lstUserActivityLog){
            UserActivityLogDto dto =   modelMapper.map(log,UserActivityLogDto.class);
            LocalDateTime logDate=log.getLogDate();
            String logDateStr="";
            if(logDate!=null)
             logDateStr =  logDate.getDayOfMonth()+"/" + logDate.getMonthValue()+"/"+ logDate.getYear(); // mm/dd/yyyy


            String userName =log.getUser().getFirstName()+ " " +log.getUser().getLastName();
            dto.setUserName(userName);
            dto.setLogDate(logDateStr);
            lstUserActivityLogDtos.add(dto);
        }

        return new ResponseEntity<>(lstUserActivityLogDtos, HttpStatus.OK);
   }


    @RequestMapping(value = "/getActivityLoglistPaging", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getActivityLoglistPaging(@RequestBody SearchDto search) {

        //String fromdate = search.getFromDate()==null? null: search.getFromDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().toString();
        //String todate = search.getToDate()==null? null: search.getToDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().toString();
        // List<UserActivityLog> lstUserActivityLog= userActivityLogService.searchAll(search.getSearch());
        Page<UserActivityLog> lstUserActivityLog= userActivityLogService.getActivityLogPaging(search.getFromDate(),search.getToDate(),search.getSearch(),search.getPage()-1,search.getSizePerPage());
        long totalRecords= lstUserActivityLog.getTotalElements();
        //if(lstUserActivityLog.getTotalPages()==1 ||lstUserActivityLog.getTotalPages()==0)
       // {
            //totalPages=lstUserActivityLog.getTotalPages();
       // }
        //else if(lstUserActivityLog.getTotalPages()>1) {
            //totalPages = lstUserActivityLog.getTotalPages() - 1;
        //}
        List<UserActivityLogDto> lstUserActivityLogDtos=new ArrayList<UserActivityLogDto>();

        for(UserActivityLog log:lstUserActivityLog){
            UserActivityLogDto dto =   modelMapper.map(log,UserActivityLogDto.class);
            LocalDateTime logDate=log.getLogDate();
           //String date=log.getLogDate().toString("dd-MMM-yyyy");
            String logDateStr="";
            if(logDate!=null)
                logDateStr =  logDate.getMonthValue()+"/" +  logDate.getDayOfMonth()+"/"+ logDate.getYear(); // mm/dd/yyyy

            String userName =log.getUser().getFirstName()+ " " +log.getUser().getLastName();
            dto.setUserName(userName);
            dto.setLogDate(logDateStr);
            dto.setTotalSize(totalRecords);
            lstUserActivityLogDtos.add(dto);
        }

        return new ResponseEntity<>(lstUserActivityLogDtos, HttpStatus.OK);
    }
}
