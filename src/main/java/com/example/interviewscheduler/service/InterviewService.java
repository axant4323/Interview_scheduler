package com.example.interviewscheduler.service;

import com.example.interviewscheduler.model.Interview;
import com.example.interviewscheduler.repository.InterviewRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InterviewService {
    private final InterviewRepository repository;
    public InterviewService(InterviewRepository repository) { this.repository = repository; }
    public List<Interview> findAll() { return repository.findAll(); }
    public void save(Interview i) { repository.save(i); }
    public void delete(Integer id) { repository.deleteById(id); }
}