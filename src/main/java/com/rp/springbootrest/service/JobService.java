package com.rp.springbootrest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rp.springbootrest.model.JobPost;
import com.rp.springbootrest.repo.JobRepo;

@Service
public class JobService {
	@Autowired
	private JobRepo jobRepo;
	public List<JobPost> getAllJobs() {
		// TODO Auto-generated method stub
		return jobRepo.getAllJobs() ;
	}
	public JobPost getJobById(int postId) {
		// TODO Auto-generated method stub
		return jobRepo.getJobById(postId);
	}
    public void addJob(JobPost jobPost) {
    	jobRepo.addJob(jobPost);

    }
	public void jobUpdate(JobPost jobPost, int postId) {
		// TODO Auto-generated method stub
		jobRepo.jobUpdate(jobPost,postId);
		
	}
	public void deleteJobById(int postId) {
		// TODO Auto-generated method stub
		jobRepo.deleteJobById(postId);
	}

}
