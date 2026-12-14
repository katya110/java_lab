package com.workshop.repair.application;

import com.workshop.repair.domain.model.Technician;
import com.workshop.repair.domain.repository.TechnicianRepository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

final class InMemoryTechnicianRepository implements TechnicianRepository {

    private final ConcurrentHashMap<Long, Technician> storage = new ConcurrentHashMap<>();

    @Override
    public Technician save(Technician technician) {
        storage.put(technician.id(), technician);
        return technician;
    }

    @Override
    public Optional<Technician> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }

    @Override
    public List<Technician> findAll() {
        return List.copyOf(storage.values());
    }
}
