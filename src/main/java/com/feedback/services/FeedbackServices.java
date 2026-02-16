package com.feedback.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedback.model.Feedbacks;
import com.feedback.repository.FeedbackRepository;

@Service
public class FeedbackServices {

	@Autowired
	private FeedbackRepository feedbackRepository;


	public List<Feedbacks> getallFeedbacks(){
		return feedbackRepository.findAll();
	}
	
	public Feedbacks getbyid(Integer id) {
		return feedbackRepository.findById(id).orElseThrow();
	}
	
	public Feedbacks savefeedback(Feedbacks feed) {
		return feedbackRepository.save(feed);
	}
	
	public void deletefeedback(Integer id) {
		feedbackRepository.deleteById(id);
	}
	
	public List<Feedbacks> myFeedbacks(Integer id){
		
	return	feedbackRepository.getmyfeeds(id);
	}
}
