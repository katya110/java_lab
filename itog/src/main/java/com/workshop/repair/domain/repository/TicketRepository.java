package com.workshop.repair.domain.repository;

import com.workshop.repair.domain.model.RepairTicket;

import java.util.List;
import java.util.Optional;
import java.util.function.UnaryOperator;

public interface TicketRepository {

    Long nextId();

    RepairTicket save(RepairTicket ticket);

    Optional<RepairTicket> findById(Long id);

    List<RepairTicket> findAll();

    RepairTicket updateAtomically(Long id, UnaryOperator<RepairTicket> updater);
}
