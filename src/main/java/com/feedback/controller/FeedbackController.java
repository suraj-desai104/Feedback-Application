package com.feedback.controller;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.feedback.model.Feedbacks;
import com.feedback.services.FeedbackServices;

import jakarta.servlet.http.HttpSession;

@Controller
public class FeedbackController {

	@Autowired
	private FeedbackServices feedServices;
	
	@PostMapping("sendFeed")
	public String saveFeedback(@RequestParam("feed") String feed,Feedbacks f,HttpSession session,Model model) {
		
		if(!feed.equals("")) {
		
		f.setFeedback(feed);
        f.setDate(LocalDate.now()+"");
        f.setUserid((int)session.getAttribute("userid"));
        System.out.println((int)session.getAttribute("userid"));
        feedServices.savefeedback(f);
        return "Home";
		}else {
		model.addAttribute("error", "Fill textArea")	;
		return "Home";
		}
		
	}
	
	@GetMapping("feedlist")
	public String viewmyFeedbacks(Model model,HttpSession session) {
		
		if((int)session.getAttribute("userid")==0) {
			model.addAttribute("role", "ADMIN");
			model.addAttribute("feedbacks",feedServices.getallFeedbacks());
			}else {
				model.addAttribute("feedbacks", feedServices.myFeedbacks((int)session.getAttribute("userid")));
				model.addAttribute("role", "USER");
			}
		
		return "Admin";
	}
	
	
	

	@GetMapping("delete/{id}")
	public String deletefedd(@RequestParam("id") Integer id)
	{
		feedServices.deletefeedback(id);
		
		
		return "redirect:/feedlist";
	}
	
	@GetMapping("update/{id}")
	public String updateForm(@RequestParam("id") Integer id, Model model) {
		
		model.addAttribute("feed",feedServices.getbyid(id));
		return "updatefeedbacks";
	}
	
	@PostMapping("update/done/{id}")
	public String updateDone(@RequestParam("id") Integer id,@ModelAttribute("feed") Feedbacks feed,Model model,HttpSession session) {
		
	Feedbacks	f=feedServices.getbyid(id);
	f.setFeedback(feed.getFeedback());
	
	feedServices.savefeedback(f);
	if((int)session.getAttribute("userid")==0) {
	model.addAttribute("feedbacks",feedServices.getallFeedbacks());
	}else {
		model.addAttribute("feedbacks", feedServices.myFeedbacks((int)session.getAttribute("userid")));
	}
	
	return "redirect:/feedlist";
	}
	

	
	@GetMapping("logout")
	public String Logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}
	
	@GetMapping("addfeed")
	public String add() {
		
		return "Home";
	}
	
	@GetMapping("view/{id}")
	public String viewFeedback(@RequestParam("id")Integer id,Model model) {
		
		model.addAttribute("feed", feedServices.getbyid(id));
		
		return "viewFeed";
		
		
	}
	
	@GetMapping("update/addfedd")
	public String addfeed() {
		
		
		return "redirect:/feedlist";
	}
	@GetMapping("view/addfedd")
	public String viewfeed() {
		
		
		return "redirect:/feedlist";
	}
	
	
	
	
}
