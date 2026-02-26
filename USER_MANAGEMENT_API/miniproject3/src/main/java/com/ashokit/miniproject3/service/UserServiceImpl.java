package com.ashokit.miniproject3.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.ashokit.miniproject3.bindingclasses.AccountActivate;
import com.ashokit.miniproject3.bindingclasses.Login;
import com.ashokit.miniproject3.bindingclasses.User;
import com.ashokit.miniproject3.entity.UserManagement;
import com.ashokit.miniproject3.repo.UserManagementRepo;
import com.ashokit.miniproject3.utilemail.EmailSend;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserManagementRepo userrepo;
	@Autowired
	private EmailSend emailsend;
	private Random random;

	@Override
	public boolean userregister(User user) {
		UserManagement u = new UserManagement();
		u.setPassword(randompassword());
		u.setAccStatus("IN-ACTIVE");
		BeanUtils.copyProperties(user,u );
		UserManagement save = userrepo.save(u);
		String subject = "your registration is successful";
		String filename = "EMAIL-BODY-TEXT.txt";
		String body = mailbody(u.getFullName(), u.getPassword(), filename);
		emailsend.sendmail(user.getEmailId(), subject, body);
		return save.getId() != null;
	}

	@Override
	public boolean accactivation(AccountActivate accactivate) {
		UserManagement u = new UserManagement();
		u.setEmailId(accactivate.getEmail());
		u.setPassword(accactivate.getTempPass());
		Example<UserManagement> of = Example.of(u);
		List<UserManagement> all = userrepo.findAll(of);
		if (all.isEmpty()) {
			return false;
		} else {
			UserManagement userManagement = all.get(0);
			userManagement.setPassword(accactivate.getNewPass());
			userManagement.setAccStatus("ACTIVE");
			UserManagement save = userrepo.save(userManagement);
			return true;

		}

	}

	@Override
	public List<User> findall() {
		List<UserManagement> all = userrepo.findAll();
		List<User> user = new ArrayList<>();
		all.forEach(entity -> {
			// User u =new
			// User(entity.getFullName(),entity.getEmailId(),entity.getMobileNumber(),entity.getGender(),entity.getDob(),entity.getSsn());
			User u = new User();// u can write in these two ways for above one you need allargs constructor for
								// below just setters and getters are enough
			u.setFullName(entity.getFullName());// why we nned to write user =new User() when objects storing one by one
												// in entity.
			u.setEmailId(entity.getEmailId());// because here ou have created list object for user so if you store
												// entity.getFullName() into user it doesnt store
			u.setMobileNumber(entity.getMobileNumber());// because it isusermanagement data but it is expecting user
														// data so that why we create user object and store that
														// usermanagement data into user so we can store it into list of
														// users
			u.setGender(entity.getGender());
			u.setDob(entity.getDob());
			u.setSsn(entity.getSsn());
			user.add(u);
		});

		return user;
	}

	@Override
	public User findbyid(Integer id) {
		Optional<UserManagement> byId = userrepo.findById(id);

		if (byId.isPresent()) {
			UserManagement u = byId.get();
			User user = new User();

			BeanUtils.copyProperties(u, user);
			return user;
		}
		return null;

	}

	@Override
	public boolean deletebyid(Integer id) {
		try {
			userrepo.deleteById(id);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean accstatus(Integer id, String status) {
		Optional<UserManagement> byId = userrepo.findById(id);
		if (byId.isPresent()) {
			UserManagement u = byId.get();
			u.setAccStatus(status);
			return true;
		}

		return false;
	}

	@Override
	public String login(Login login) {
		UserManagement u = new UserManagement();
		u.setEmailId(login.getEmail());
		u.setPassword(login.getPassword());
		Example<UserManagement> of = Example.of(u);
		List<UserManagement> all = userrepo.findAll(of);
		if (all.isEmpty()) {
			return "INVALID CREDENTIALS";
		} else {
			UserManagement user = all.get(0);
			if (user.getAccStatus().equals("ACTIVE")) {
				return "SUCCESS";
			} else {
				return "ACCOUNT NOT ACTIVATED";
			}
		}
		

	}

	@Override
	public String forgotpass(String email) {
		UserManagement u = new UserManagement();
		u.setEmailId(email);
		Example<UserManagement> of = Example.of(u);
		List<UserManagement> all = userrepo.findAll(of);
		if (all.isEmpty()) {
			return "invalid email";
		} else {
			UserManagement userManagement = all.get(0);
			String subject = "password sent successsfully";
			String filename = "FORGOT-PASS-MAIL.txt";
			String body = mailbody(userManagement.getFullName(), userManagement.getPassword(), filename);
			emailsend.sendmail(u.getEmailId(), subject, body);

		}

		return null;
	}

	private String randompassword() {
		String capletters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String smaletters = "abcdefghijklmnopqrstuvwxyz";
		String numbers = "0123456789";
		String randompass = capletters + smaletters + numbers;
		int size = 8;

		StringBuilder sb = new StringBuilder();
		//Random random = new Random();
		for (int i = 0; i < size; i++) {
			int index = random.nextInt(randompass.length());
			char charAt = randompass.charAt(index);
			sb.append(charAt);

		}
		return sb.toString();
	}

	private String mailbody(String fullname, String password, String filename) {
		String url = "";
		String mailbody =null;
		try(FileReader fr = new FileReader(filename);BufferedReader br = new BufferedReader(fr);
				) {
			//FileReader fr = new FileReader(filename);// its work to open the file and it can read the file character by
														// character
			//BufferedReader br = new BufferedReader(fr);// it helps to read the file faster
			StringBuilder sb = new StringBuilder();// here in emailsend class body data type is string so i am taking
													// stringbuilder here and also to store entire file data in one
													// object
			String line = br.readLine();// so here file will be read faster as buffer is written
			while (line != null) {
				sb.append(line);
				line = br.readLine();// it reads the next line if i dont write the the loop will iterate infinite
										// times
										// it reads first line and checks null or not and stores it into sb and and
										// again it checks the loop as the br.readLine() is before while loop
			}
			//br.close();
			mailbody = sb.toString();// here i have written this to replace full string as with string builder it is
										// not possible and also body variable data type is String
			mailbody=mailbody.replace("{FULLNAME}", fullname);
			mailbody=mailbody.replace("{TEMP-PASS}", password);
			mailbody=mailbody.replace("{URL}", url);
			mailbody=mailbody.replace("{PASSWORD}", password);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return mailbody;

	}

}
