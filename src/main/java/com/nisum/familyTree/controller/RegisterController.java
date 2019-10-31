package com.nisum.familyTree.controller;

import com.nisum.familyTree.dto.EmailDto;
import com.nisum.familyTree.dto.UserDto;
import com.nisum.familyTree.enums.RegistrationStatus;
import com.nisum.familyTree.model.User;
import com.nisum.familyTree.model.UserPreference;
import com.nisum.familyTree.repository.UserRepository;
import com.nisum.familyTree.service.EmailService;

import com.nisum.familyTree.service.UserPreferenceService;
import com.nisum.familyTree.service.UserService;
import com.nisum.familyTree.util.EmailUtil;
import com.nisum.familyTree.util.PreferenceContants;

import org.modelmapper.ModelMapper;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.MailException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;


@RestController
public class RegisterController {
	@Value("${websitelink}")
	String websitelink;
	/*@Value("${email.sender}")
	String senderEmail;*/
	@Value("${admin.username}")
	String adminUsername;

    private BCryptPasswordEncoder bCryptPasswordEncoder;
	private UserService userService;
	private EmailUtil emailUtil;
	private ModelMapper modelMapper;
	private UserPreferenceService userPreferenceService;
	private UserRepository userRepository;
	private EmailService emailService;
	private static final org.slf4j.Logger log = LoggerFactory.getLogger(RegisterController.class);

	@Autowired
	public RegisterController(BCryptPasswordEncoder bCryptPasswordEncoder,
			UserService userService, EmailUtil emailUtil,ModelMapper modelMapper,UserPreferenceService userPreferenceService,UserRepository userRepository,EmailService emailService) {
		this.bCryptPasswordEncoder = bCryptPasswordEncoder;
		this.userService = userService;
		this.modelMapper = modelMapper;
		this.emailUtil=emailUtil;
		this.userPreferenceService= userPreferenceService;
		this.userRepository=userRepository;
		this.emailService=emailService;
	}

	// Process form input data
	@RequestMapping(value = "/register", method = RequestMethod.POST)
	public UserDto processRegistrationForm(@RequestBody @Valid UserDto userDto, BindingResult bindingResult, HttpServletRequest request) {

		User userInfo = modelMapper.map(userDto,User.class);
		userInfo.setRegistrationStatus(RegistrationStatus.PENDING_APPROVAL);
		userInfo.setPassword(bCryptPasswordEncoder.encode(userInfo.getPassword()));
		userService.saveUser(userInfo);
		sendRegisterEmailToAdmin(userInfo);
        sendRegisterEmailToUser(userInfo);
		saveUserPreferenceList(userInfo);
        userDto.setId(userInfo.getId());
		return userDto;
	}

	public void sendRegisterEmailToAdmin(User userInfo){

		User user = userRepository.findByUserName(adminUsername);
		final  StringBuilder body= new StringBuilder();

		final StringBuilder subject=new StringBuilder("Notification: ");




		try {
			subject.append("New User Approval Pending");
			new Thread(() -> {
				//Do whatever

				EmailDto emailDto = emailUtil.prepareToAdminRegisterEmail(user,userInfo,subject.toString());
				emailService.prepareAndSend(emailDto);
			}).start();

		}
		catch (Exception ex)
		{
			throw ex;

		}
	}

	public void sendRegisterEmailToUser(User userInfo){

		final  StringBuilder body= new StringBuilder();
		final StringBuilder subject=new StringBuilder();
		try {

			subject.append("Welcome to Dhadabouy and Mohammady family website");
        	new Thread(() -> {
				EmailDto emailDto = emailUtil.prepareToUserRegisterEmail(userInfo,subject.toString());
				emailService.prepareAndSend(emailDto);

			}).start();


		}
		catch (Exception ex)
		{
			throw ex;

		}
	}

	public void saveUserPreferenceList(User user)
	{
		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		List<UserPreference> userPreferenceList =new ArrayList<UserPreference>();
		UserPreference userPreference1=new UserPreference();
		userPreference1.setUser(user);
		userPreference1.setKeyName(PreferenceContants.templateKey);
		userPreference1.setValue(PreferenceContants.fullName);
		userPreference1.setCreatedBy(userName);
		userPreference1.setCreatedDate(LocalDateTime.now());
		userPreferenceList.add(userPreference1);

		UserPreference userPreference2=new UserPreference();
		userPreference2.setUser(user);
		userPreference2.setKeyName(PreferenceContants.themeKey);
		userPreference2.setValue(PreferenceContants.Trendy);
		userPreference2.setCreatedBy(userName);
		userPreference2.setCreatedDate(LocalDateTime.now());
		userPreferenceList.add(userPreference2);
		userPreferenceService.saveUserPreferenceList(userPreferenceList);
	}

	// Process form input data
	@RequestMapping(value = "/validateUserName", method = RequestMethod.POST)
	public ResponseEntity<?> validateUserName(@RequestBody UserDto userDto) {
		String result;
		User user=userService.findByUserName(userDto.getUserName());
		if (user!=null)
		{
                ResponseEntity<String> responseEntity = new ResponseEntity<>("The Username Already Exists.",
					HttpStatus.FOUND);
			return responseEntity;
		}
		else
			return new ResponseEntity<String>("User Available",HttpStatus.OK);
		//return result;
	}

	// Process form input data
	@RequestMapping(value = "/validateEmail", method = RequestMethod.POST)
	public ResponseEntity<?> validateEmail(@RequestBody UserDto userDto) {

		User user=userService.findByEmail(userDto.getEmail());
		if (user!=null)
		{
           // return new ResponseEntity<Error>(HttpStatus.NOT_FOUND,"The User ALready Exists.");
			ResponseEntity<String> responseEntity = new ResponseEntity<>("The Email Already Exists.",
					HttpStatus.FOUND);
			return responseEntity;
		}
		else
            return new ResponseEntity<String>("Email Available",HttpStatus.OK);

	}

	@RequestMapping(value = "/forgetPassword", method = RequestMethod.POST)
	public ResponseEntity<?> forgetPassword(@RequestBody UserDto userDto)
	{

		User user=userService.findByEmail(userDto.getEmail());
		if (user!=null)
		{	String password=emailUtil.generateRandom(8);
			final StringBuilder subject=new StringBuilder();

			try {
                user.setPassword(bCryptPasswordEncoder.encode(password));
                userService.saveUser(user);
				subject.append("Dadabouy and Mohammady Family Tree - Reset Password");
				log.info("start forgot password email");
				new Thread(() -> {
					log.info("start forgot thread start");
					EmailDto emailDto = emailUtil.prepareResetPasswordEmail(password, user.getEmail(), subject.toString(),user.getUserName());
					emailService.prepareAndSend(emailDto);
				}).start();
	    		ResponseEntity<String> responseEntity = new ResponseEntity<>("The Email Sent Successfully.",
						HttpStatus.OK);
				log.info("start forgot thread complete");
				return responseEntity;
            }
			catch(NullPointerException  ex)
			{
				return new ResponseEntity<String>(ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
			}
            catch (MailAuthenticationException ex)
			{
				return new ResponseEntity<String>("Authentication Failed",HttpStatus.INTERNAL_SERVER_ERROR);
			}

			catch (MailException ex)
			{
				return new ResponseEntity<String>(ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
			}
			catch (Exception ex)
			{
				return new ResponseEntity<String>(ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
			}



		}
		else
			return new ResponseEntity<String>("No user exists with provided e-mail",HttpStatus.NOT_FOUND);

	}
}