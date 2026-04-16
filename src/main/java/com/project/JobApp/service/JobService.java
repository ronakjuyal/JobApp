package com.project.JobApp.service;

import com.project.JobApp.model.JobPost;
import com.project.JobApp.repository.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService{
    @Autowired
    JobRepo jobRepo;
    public void addJob(JobPost job){
        jobRepo.addJob(job);
    }

    public List<JobPost> getAllJobs() {
        return jobRepo.getAllJobs();
    }
}
