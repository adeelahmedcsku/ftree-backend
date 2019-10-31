package com.nisum.familyTree.controller;

import com.nisum.familyTree.configuration.EmailConfig;
import com.nisum.familyTree.dto.EmailDto;
import com.nisum.familyTree.dto.UserDto;
import com.nisum.familyTree.enums.RegistrationStatus;
import com.nisum.familyTree.model.User;
import com.nisum.familyTree.model.UserChangeRequest;
import com.nisum.familyTree.repository.UserActivityLogRepository;
import com.nisum.familyTree.repository.UserChangeRequestRepository;
import com.nisum.familyTree.repository.UserRepository;
import com.nisum.familyTree.service.EmailService;
import com.nisum.familyTree.service.UserPreferenceService;
import com.nisum.familyTree.service.UserService;
import com.nisum.familyTree.util.EmailUtil;
import com.nisum.familyTree.util.ExceptionUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import javax.transaction.Transactional;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("user")
public class UserController {

    @Value("${websitelink}")
    String websitelink;


    private BCryptPasswordEncoder bCryptPasswordEncoder;
    private ModelMapper modelMapper;
    private UserService userService;
    private EmailService emailService;
    private EmailUtil emailUtil;
    private UserPreferenceService userPreferenceService;
    private UserRepository userRepository;
    private UserActivityLogRepository userActivityLogRepository;
    private UserChangeRequestRepository userChangeRequestRepository;


    @Autowired
    public UserController(UserService userService,BCryptPasswordEncoder bCryptPasswordEncoder, ModelMapper modelMapper,
                          EmailUtil emailUtil,EmailService emailService,UserPreferenceService userPreferenceService,UserRepository userRepository,UserActivityLogRepository userActivityLogRepository,UserChangeRequestRepository userChangeRequestRepository) {
        this.userService = userService;
        this.modelMapper = modelMapper;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.emailService=emailService;
        this.emailUtil=emailUtil;
        this.userPreferenceService=userPreferenceService;
        this.userRepository=userRepository;
        this.userActivityLogRepository=userActivityLogRepository;
        this.userChangeRequestRepository=userChangeRequestRepository;
    }

    @RequestMapping(value = "/list", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getUserList() {
        List<User> userList = userService.findAllUsers();
//		List<User> userList = new ArrayList<>();
//		sourceUserList.forEach(userList::add);
        List<UserDto> userDtoList = new ArrayList<>();
        for (User user : userList) {
            UserDto userDto = modelMapper.map(user, UserDto.class);
            if (user.getRegistrationStatus().equals(RegistrationStatus.ENABLED))
                userDto.setEnabled(true);
            else
                userDto.setEnabled(false);

            userDto.setStatusTitle(user.getRegistrationStatus().getTitle());
            userDtoList.add(userDto);



        }
        return new ResponseEntity<>(userDtoList, HttpStatus.OK);

    }

    @RequestMapping(value = "/list", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateUserList(@RequestBody @Valid List<UserDto> userDtoList) {
        List<User> userList = new ArrayList<>();
        for (UserDto userDto : userDtoList) {
            User user = modelMapper.map(userDto, User.class);
            userList.add(user);
        }
        userService.saveUserList(userList);
        return new ResponseEntity<>(userDtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/updateUserStatus", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateUserStatus(@RequestBody @Valid UserDto userDto) {
        User user=userService.findOne(userDto.getId());

        final StringBuilder subject=new StringBuilder("Notification: ");
       try {
           if (userDto.isEnabled()) {
               user.setRegistrationStatus(RegistrationStatus.DISABLED);
               subject.append("User has been disabled by Administrator.");
           } else {
               user.setRegistrationStatus(RegistrationStatus.ENABLED);
               subject.append("User has been Approved by Administrator.");
           }
           userService.saveUser(user);
           new Thread(() -> {
               //Do whatever

               EmailDto emailDto = emailUtil.prepareUserApproveOrDisableddEmail(user.getUserName(),user.getEmail(), subject.toString(),userDto.isEnabled());
               emailService.prepareAndSend(emailDto);

           }).start();

           return new ResponseEntity<>(user, HttpStatus.OK);
       }
       catch (Exception ex)
       {
           return new ResponseEntity<>(ex.getMessage(), HttpStatus.EXPECTATION_FAILED);
       }


    }


    @Transactional
    @RequestMapping(value = "/deleteUser", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> deleteUser(@RequestBody UserDto userDto) throws ExceptionUtil {
        User user=userService.findOne(userDto.getId());
       //final  StringBuilder body= new StringBuilder();
       // final StringBuilder subject=new StringBuilder("Notification: ");
        try {
            List<UserChangeRequest> lstUserChangeRequest = userChangeRequestRepository.findUserChangeRequestByUser_id(user.getId());
                if(lstUserChangeRequest.size()>0)
                {

                   throw new ExceptionUtil("dfasffdasfd");
                    //throw new DataIntegrityViolationException("This user contains pending changes in the tree");
                    //return new ResponseEntity<>("This user contains the change requests in the tree", HttpStatus.FAILED_DEPENDENCY);
                }
                else {
                    userActivityLogRepository.deleteByUser(user);
                    userPreferenceService.Delete(user);
                    userService.deleteUser(user.getId());
               }
                //subject.append("User has been removed by Administrator.");
            // this code commented because shami ahuja told us that we dont need this code and also suggested by waqas ahmed.
           /* new Thread(() -> {
                //Do whatever
                EmailDto emailDto = emailUtil.prepareToUserDeleteRegisterEmail(user.getUserName(),user.getEmail(), subject.toString());
                emailService.prepareAndSend(emailDto);

            }).start();*/

            return new ResponseEntity<>(user, HttpStatus.OK);
        }
        catch (ExceptionUtil ex)
        {
            return new ResponseEntity<>("This user contains pending changes in the family tree and cannot be deleted.", HttpStatus.EXPECTATION_FAILED);
        }
        catch (Exception ex)
        {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.EXPECTATION_FAILED);
        }


    }

    @RequestMapping(value = "/getUserDetail", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getUserDetail(long id){
        User user = userService.findOne(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @RequestMapping(value = "/updateUserProfile", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateUserProfile(@RequestBody @Valid UserDto userDto){
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUserName(userName);
        //User user=userService.findOne(userDto.getId());
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setEmail(userDto.getEmail());
        user.setCountry(userDto.getCountry());
        user.setState(userDto.getState());
        user.setCity(userDto.getCity());
        user.setAddress_line1(userDto.getAddress_line1());
        user.setAddress_line2(userDto.getAddress_line2());
        user.setPhoneNumber(userDto.getPhoneNumber());
        user.setZipCode(userDto.getZipCode());

        userService.saveUser(user);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @RequestMapping(value = "/resetPassword", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> resetPassword(@RequestBody @Valid UserDto userDto)
    {
        User user=userService.findOne(userDto.getId());
        if(user!=null) {
            if(bCryptPasswordEncoder.matches(userDto.getPassword(),user.getPassword())){
                user.setPassword(bCryptPasswordEncoder.encode(userDto.getNewPassword()));
                userService.saveUser(user);

                return new ResponseEntity<>(user, HttpStatus.OK);
            }
            else
                return new ResponseEntity<>("Old Password is Incorrect.", HttpStatus.NOT_ACCEPTABLE);
        }
        else
            return new ResponseEntity<>("User Not Found", HttpStatus.NOT_FOUND);
    }
}