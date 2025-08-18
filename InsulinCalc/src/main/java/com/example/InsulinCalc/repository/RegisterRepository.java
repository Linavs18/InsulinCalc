package com.example.InsulinCalc.repository;

import com.example.InsulinCalc.model.Register;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegisterRepository extends JpaRepository<Register,Long> {
}
