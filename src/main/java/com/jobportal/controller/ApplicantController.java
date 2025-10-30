package com.jobportal.controller;

import com.jobportal.model.Application;
import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.jobportal.service.ApplicationService;
import com.jobportal.service.JobService;
import com.jobportal.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/applicant")
@RequiredArgsConstructor
public class ApplicantController {
    
    private final JobService jobService;
    private final ApplicationService applicationService;
    private final UserService userService;
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User applicant = userService.findByUsername(authentication.getName());
        List<Application> applications = applicationService.getApplicationsByApplicant(applicant);
        model.addAttribute("applications", applications);
        return "applicant/dashboard";
    }
    
    @GetMapping("/jobs")
    public String browseJobs(@RequestParam(required = false) String keyword,
                           @RequestParam(required = false) String location,
                           @RequestParam(required = false) String jobType,
                           Authentication authentication,
                           Model model) {
        User applicant = userService.findByUsername(authentication.getName());
        List<Job> jobs;
        
        if (keyword != null || location != null || jobType != null) {
            jobs = jobService.searchJobs(keyword, location, jobType);
        } else {
            jobs = jobService.getAllActiveJobs();
        }
        
        model.addAttribute("jobs", jobs);
        model.addAttribute("keyword", keyword);
        model.addAttribute("location", location);
        model.addAttribute("jobType", jobType);
        return "applicant/browse-jobs";
    }
    
    @GetMapping("/jobs/{id}")
    public String viewJob(@PathVariable Long id, 
                         Authentication authentication,
                         Model model) {
        Job job = jobService.getJobById(id);
        User applicant = userService.findByUsername(authentication.getName());
        boolean hasApplied = applicationService.hasApplied(job, applicant);
        
        model.addAttribute("job", job);
        model.addAttribute("hasApplied", hasApplied);
        return "applicant/view-job";
    }
    
    @GetMapping("/jobs/{id}/apply")
    public String showApplicationForm(@PathVariable Long id, Model model) {
        Job job = jobService.getJobById(id);
        model.addAttribute("job", job);
        model.addAttribute("application", new Application());
        return "applicant/apply-job";
    }
    
    @PostMapping("/jobs/{id}/apply")
    public String applyForJob(@PathVariable Long id,
                             @ModelAttribute Application application,
                             Authentication authentication) {
        User applicant = userService.findByUsername(authentication.getName());
        Job job = jobService.getJobById(id);
        
        application.setJob(job);
        application.setApplicant(applicant);
        
        try {
            applicationService.applyForJob(application);
            return "redirect:/applicant/dashboard?applied";
        } catch (RuntimeException e) {
            return "redirect:/applicant/jobs/" + id + "?error=" + e.getMessage();
        }
    }
}
