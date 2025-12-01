package com.rp.springbootrest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.rp.springbootrest.model.JobPost;
import com.rp.springbootrest.service.JobService;

//@Controller
@RestController
public class JobRestController {
	@Autowired
	private JobService jobService;
	@GetMapping("jobposts")
	@ResponseBody
	//responsebody it will tel the controller im not returning view and im returing response.
	public List<JobPost>getALLJobPosts(){
	 return jobService.getAllJobs();
	}
	@GetMapping("jobposts/{postId}")
	public JobPost getJobById(@PathVariable("postId") int postId) {
		return jobService.getJobById(postId);
	}
	@PostMapping("jobposts")
	public JobPost addJob(@RequestBody JobPost jobPost) {
		jobService.addJob(jobPost);
		return jobPost;
	}
	@PutMapping("jobposts/{postId}")
	public void jobUpdate(@RequestBody JobPost jobPost,@PathVariable("postId")int postId) {
		
		jobService.jobUpdate(jobPost,postId);
	}
	@DeleteMapping("jobposts/{postId}")
	public void deleteJob(@PathVariable("postId")int postId) {
		jobService.deleteJobById(postId);
	}
}
