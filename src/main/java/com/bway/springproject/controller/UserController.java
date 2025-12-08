package com.bway.springproject.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bway.springproject.model.User;
import com.bway.springproject.repository.ProductRepository;
import com.bway.springproject.repository.UserRepository;
import com.bway.springproject.service.UserService;
import com.bway.springproject.utils.VerifyRecaptcha;


import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class UserController {
	@Autowired
	private UserService userService;

	@Autowired
	private UserRepository userRepo;
	@Autowired
	private ProductRepository prodRepo;
	
	@GetMapping("/")
	public String index(Model model) {
		
		model.addAttribute("pList",prodRepo.findAll());
		return "CustomerHome";
		
	}

	@GetMapping({ "/login" })
	public String getLogin() {
		return "LoginForm";

	}

	@GetMapping("/signup")
	public String getSignup() {

		return "SignupForm";

	}

	@PostMapping("/login")
	public String postlogin(@ModelAttribute User user, Model model, HttpSession session,
			@RequestParam("g-recaptcha-response") String gRecCode) throws IOException {

		// verify recaptch
		if (VerifyRecaptcha.verify(gRecCode)) {
			
			log.info("----------- login success ----------");

			user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
			User usr = userService.login(user.getUsername(), user.getPassword());

			if (usr != null) {
				session.setAttribute("activeuser", usr);
				session.setMaxInactiveInterval(500);

//				model.addAttribute("uname", usr.getFname());
				
				if(usr.getRole().equalsIgnoreCase("CUSTOMER")) {
					model.addAttribute("pList",prodRepo.findAll());
					return "CustomerHome";
				}
				return "Home";
			}

		} else {
			model.addAttribute("message", "user not found !!");
			return "LoginForm";
		}
		model.addAttribute("message", "You are Robot !!");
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

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		
		log.info("----------- logout success ----------");
		session.invalidate();
		return "LoginForm";

	}

	@GetMapping("/profile")
	public String getProfile() {
		return "ProfileForm";
	}

}
