package com.bway.springproject.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bway.springproject.model.User;
import com.bway.springproject.repository.UserRepository;
import com.bway.springproject.service.UserService;

@Service
public class UserServiceImpl  implements UserService{
	@Autowired
	private UserRepository userRepo;

	@Override
	public void signup(User u) {
		// TODO Auto-generated method stub
		userRepo.save(u);
		
	}

	@Override
	public User login(String un, String psw) {
		// TODO Auto-generated method stub
		return userRepo.findByUsernameAndPassword(un, psw);
	}



	
	

}
