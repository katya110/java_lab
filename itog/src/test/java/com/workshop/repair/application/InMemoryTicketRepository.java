package com.workshop.repair.application;

import com.workshop.repair.domain.exception.TicketNotFoundException;
import com.workshop.repair.domain.model.RepairTicket;
import com.workshop.repair.domain.repository.TicketRepository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.UnaryOperator;

final class InMemoryTicketRepository implements TicketRepository {

    private final ConcurrentHashMap<Long, RepairTicket> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public RepairTicket save(RepairTicket ticket) {
        storage.put(ticket.id(), ticket);
        sequence.accumulateAndGet(ticket.id(), Math::max);
        return ticket;
    }

    @Override
    public Optional<RepairTicket> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<RepairTicket> findAll() {
        return List.copyOf(storage.values());
    }

    @Override
    public RepairTicket updateAtomically(Long id, UnaryOperator<RepairTicket> updater) {
        return storage.compute(id, (key, existing) -> {
            if (existing == null) {
                throw new TicketNotFoundException(id);
            }
            return updater.apply(existing);
        });
    }
}
