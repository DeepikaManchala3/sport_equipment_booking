package com.example.subbu.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.subbu.model.Sample;

public interface SampleRepository extends JpaRepository<Sample, Long> {
    Sample findByEmailAndPassword(String email, String password);
}