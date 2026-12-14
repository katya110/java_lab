package com.workshop.repair.domain.repository;

import com.workshop.repair.domain.model.Technician;

import java.util.List;
import java.util.Optional;

public interface TechnicianRepository {

    Technician save(Technician technician);

    Optional<Technician> findById(Long id);

    boolean existsById(Long id);

    List<Technician> findAll();
}
