package com.feedback.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.feedback.model.Feedbacks;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedbacks, Integer> {

	
	@Query("select f from Feedbacks f where userid=?1")
	public List<Feedbacks> getmyfeeds(Integer id);
	
	@Query("select f from Feedbacks f where userid=?1")
	public Feedbacks getmyfeed(Integer id);
}
