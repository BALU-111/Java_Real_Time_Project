package com.ashokit.miniproject3.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.miniproject3.bindingclasses.AccountActivate;
import com.ashokit.miniproject3.bindingclasses.Login;
import com.ashokit.miniproject3.bindingclasses.User;
import com.ashokit.miniproject3.service.UserServiceImpl;

@RestController
public class UserServiceRestController {
	@Autowired
	private UserServiceImpl userserviceimpl;

	@PostMapping("/register")
	public ResponseEntity<String> userregister(@RequestBody User user) {

		boolean issaved = userserviceimpl.userregister(user);
		if (issaved) {
			return new ResponseEntity<>("registration successful", HttpStatus.CREATED);
		} else {
			return new ResponseEntity<>("registration failed", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/accactivate")
	public ResponseEntity<String> accountactivation(@RequestBody AccountActivate accaccount) {
		boolean isactivated = userserviceimpl.accactivation(accaccount);

		if (isactivated) {
			return new ResponseEntity<>("your account is activated successfully", HttpStatus.OK);
		} else {
			return new ResponseEntity<>("your account activation is failed", HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping("/users")
	public ResponseEntity<List<User>> findbyall() {
		List<User> findall = userserviceimpl.findall();

		return new ResponseEntity<>(findall, HttpStatus.OK);

	}

	@GetMapping("/edit/{id}")
	public ResponseEntity<User> edit(@PathVariable Integer id) {
		User findbyid = userserviceimpl.findbyid(id);

		return new ResponseEntity<>(findbyid, HttpStatus.OK);

	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable Integer id) {

		boolean isdeleted = userserviceimpl.deletebyid(id);
		if (isdeleted) {
			return new ResponseEntity<>("deleted successfully", HttpStatus.OK);

		} else {
			return new ResponseEntity<>("delete failed", HttpStatus.INTERNAL_SERVER_ERROR);

		}

	}

	@GetMapping("/accstatus/{id}/{status}")
	public ResponseEntity<String> accstatus(@PathVariable Integer id, @PathVariable String status) {
		boolean ischanged = userserviceimpl.accstatus(id, status);
		if (ischanged) {
			return new ResponseEntity<>("status changed successfully", HttpStatus.OK);

		} else {
			return new ResponseEntity<>("status change failed", HttpStatus.INTERNAL_SERVER_ERROR);

		}

	}

	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody Login log) {
		String login = userserviceimpl.login(log);
		return new ResponseEntity<>("LOGIN SUCCESS", HttpStatus.OK);
//         else {
//        	 return new ResponseEntity<>("INVALID CREDENTIALS",HttpStatus.FORBIDDEN);
//         }
	}

	@GetMapping("/forgotpwd/{email}")
	public ResponseEntity<String> forgotpass(@PathVariable String email) {
		String forgotpass = userserviceimpl.forgotpass(email);

		return new ResponseEntity<>(forgotpass, HttpStatus.OK);

	}

}
