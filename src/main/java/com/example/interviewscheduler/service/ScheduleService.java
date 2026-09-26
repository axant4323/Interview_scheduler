package com.example.interviewscheduler.service;

import com.example.interviewscheduler.model.Schedule;
import com.example.interviewscheduler.repository.ScheduleRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ScheduleService {
    private final ScheduleRepository repository;
    public ScheduleService(ScheduleRepository repository) { this.repository = repository; }
    public List<Schedule> findAll() { return repository.findAll(); }
    public void save(Schedule s) { repository.save(s); }
    public void delete(Long id) { repository.deleteById(id); }
}
