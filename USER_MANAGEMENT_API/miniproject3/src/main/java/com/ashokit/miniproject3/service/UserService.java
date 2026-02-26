package com.ashokit.miniproject3.service;

import java.util.List;

import com.ashokit.miniproject3.bindingclasses.AccountActivate;
import com.ashokit.miniproject3.bindingclasses.Login;
import com.ashokit.miniproject3.bindingclasses.User;

public interface UserService {
	public boolean userregister(User user);

	public boolean accactivation(AccountActivate accactivate);

	public List<User> findall();

	public User findbyid(Integer id);

	public boolean deletebyid(Integer id);

	public boolean accstatus(Integer id, String status);

	public String login(Login login);

	public String forgotpass(String email);

}
