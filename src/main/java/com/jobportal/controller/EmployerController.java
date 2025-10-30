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
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/employer")
@RequiredArgsConstructor
public class EmployerController {
    
    private final JobService jobService;
    private final ApplicationService applicationService;
    private final UserService userService;
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User employer = userService.findByUsername(authentication.getName());
        List<Job> jobs = jobService.getJobsByEmployer(employer);
        model.addAttribute("jobs", jobs);
        return "employer/dashboard";
    }
    
    @GetMapping("/jobs/create")
    public String showCreateJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "employer/create-job";
    }
    
    @PostMapping("/jobs/create")
    public String createJob(@Valid @ModelAttribute("job") Job job,
                           BindingResult result,
                           Authentication authentication) {
        if (result.hasErrors()) {
            return "employer/create-job";
        }
        
        User employer = userService.findByUsername(authentication.getName());
        job.setEmployer(employer);
        jobService.createJob(job);
        return "redirect:/employer/dashboard?created";
    }
    
    @GetMapping("/jobs/{id}")
    public String viewJob(@PathVariable Long id, Model model) {
        Job job = jobService.getJobById(id);
        List<Application> applications = applicationService.getApplicationsByJob(job);
        model.addAttribute("job", job);
        model.addAttribute("applications", applications);
        return "employer/view-job";
    }
    
    @GetMapping("/jobs/{id}/edit")
    public String showEditJobForm(@PathVariable Long id, Model model) {
        Job job = jobService.getJobById(id);
        model.addAttribute("job", job);
        return "employer/edit-job";
    }
    
    @PostMapping("/jobs/{id}/edit")
    public String updateJob(@PathVariable Long id,
                           @Valid @ModelAttribute("job") Job job,
                           BindingResult result) {
        if (result.hasErrors()) {
            return "employer/edit-job";
        }
        
        Job existingJob = jobService.getJobById(id);
        existingJob.setTitle(job.getTitle());
        existingJob.setDescription(job.getDescription());
        existingJob.setCompanyName(job.getCompanyName());
        existingJob.setLocation(job.getLocation());
        existingJob.setSalary(job.getSalary());
        existingJob.setJobType(job.getJobType());
        existingJob.setExperienceLevel(job.getExperienceLevel());
        existingJob.setRequirements(job.getRequirements());
        existingJob.setDeadline(job.getDeadline());
        
        jobService.updateJob(existingJob);
        return "redirect:/employer/jobs/" + id + "?updated";
    }
    
    @PostMapping("/jobs/{id}/delete")
    public String deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return "redirect:/employer/dashboard?deleted";
    }
    
    @PostMapping("/applications/{id}/status")
    public String updateApplicationStatus(@PathVariable Long id,
                                         @RequestParam String status) {
        Application.ApplicationStatus newStatus = Application.ApplicationStatus.valueOf(status);
        applicationService.updateApplicationStatus(id, newStatus);
        return "redirect:/employer/dashboard?statusUpdated";
    }
}
