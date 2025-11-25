package com.bway.springproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.bway.springproject.model.User;
import com.bway.springproject.repository.UserRepository;
import com.bway.springproject.service.UserService;

@Controller
public class UserController {
	@Autowired
	private UserService userService;

	@Autowired
	private UserRepository userRepo;

	@GetMapping({ "/login", "/" })
	public String getLogin() {
		return "LoginForm";

	}

	@GetMapping("/signup")
	public String getSignup() {

		return "SignupForm";

	}

	@PostMapping("/login")
	public String postlogin(@ModelAttribute User user, Model model) {

		user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
		User usr = userService.login(user.getUsername(), user.getPassword());

		if (usr != null) {
			model.addAttribute("uname", usr.getFname());
			return "Home";
		}
		model.addAttribute("message", "usernot found");
		return "LoginForm";

	}

	@PostMapping("/signup")
	public String postSignup(@ModelAttribute User user) {
		// check duplicate user in db
		User usr = userRepo.findByUsernameAndPassword(user.getUsername(), user.getPassword());
		if (usr != null) {
			return "SignUpForm";
		}

		user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
		userService.signup(user);
		return "LoginForm";
	}

}
