package com.feedback.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.feedback.model.User;
import com.feedback.services.FeedbackServices;
import com.feedback.services.UserServices;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

	@Autowired
	private FeedbackServices feedServices;
	
	@Autowired
	private UserServices userServices;
	
	@GetMapping("/")
	public String LoginForm(HttpSession session) {
		session.invalidate();
		return "Login";
	}
	
	@PostMapping("/verify")
	public String verify(@RequestParam("username") String userName, @RequestParam("password") String pass,HttpSession session,Model model) {
		
		if(userName.contains("admin")&&pass.contains("admin")) {
			
			model.addAttribute("feedbacks",feedServices.getallFeedbacks());
			session.setAttribute("userid", 0 );
			return "Admin";
		}else {
			
			int count = 0;
			for(User u:userServices.getAlluser()) {
				
				if(u.getUsername().equals(userName)&&u.getPassword().equals(pass)) {
					session.setAttribute("userid", u.getId() );
					
					count++;
				}
			}
		
		if(count==1) {
			
		return "Home";
		}else {
			model.addAttribute("error", "Plz Enter Valid Info");
			return "Login";
		}
		}
	}
	
	@GetMapping("/signup")
	public String RegisterPage(Model model,User user) {
		
		model.addAttribute("user", user);
		return "signup";
	}
	
	@PostMapping("/register")
	public String Register(@ModelAttribute("user") User user,@RequestParam("confirmPass") String cp,Model model) {
		
		try {
		if(cp.equals(user.getPassword())&& !user.getUsername().equals("")&&
				!user.getPassword().equals("")&& !user.getEmail().equals("")) {
		userServices.RegisterUser(user);
		return "redirect:/";
		}else {
			model.addAttribute("error", "plz enter All field cearfully");
			model.addAttribute("user", new User());
			return "signup";
		}
		}catch(Exception e) {
			model.addAttribute("error", "We cant insert duplicate key");
			model.addAttribute("user", new User());
			return "signup";
		}
		
	}
	
	
}
