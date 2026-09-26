package com.example.interviewscheduler.repository;

import com.example.interviewscheduler.model.Interview;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterviewRepository extends JpaRepository<Interview, Integer> {}
