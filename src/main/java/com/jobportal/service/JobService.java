package com.jobportal.service;

import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.jobportal.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {
    
    private final JobRepository jobRepository;
    
    public List<Job> getAllActiveJobs() {
        return jobRepository.findByStatus("ACTIVE");
    }
    
    public List<Job> getJobsByEmployer(User employer) {
        return jobRepository.findByEmployer(employer);
    }
    
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Job not found"));
    }
    
    @Transactional
    public Job createJob(Job job) {
        return jobRepository.save(job);
    }
    
    @Transactional
    public Job updateJob(Job job) {
        return jobRepository.save(job);
    }
    
    @Transactional
    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }
    
    public List<Job> searchJobs(String keyword, String location, String jobType) {
        return jobRepository.searchJobs(keyword, location, jobType);
    }
}
