package service;

import java.util.ArrayList;
import java.util.List;

import model.User;

public class AuthenticationService {

	 private List<User> users = new ArrayList<>();
	 
	 private int nextUserId = 1;
	 
	 public User registerUser(String username, String password) {
		 
		User newUser = new User(nextUserId, username, password);
		
		 users.add(newUser);
		 
		 nextUserId++;
		 
		 return newUser;
		 
	 }
	 
	 public User loginUser(String username, String password) {
		 
		 for(User user : users) {
			 
			 if(user.getUsername().equals(username)&&
			 user.getPassword().equals(password)) {
				 return user;
			 }
			 
		 }
		 return null;
		 
	 }
	
}
