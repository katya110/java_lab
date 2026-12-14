package com.workshop.repair.infrastructure.config;

import com.workshop.repair.application.TicketApplicationService;
import com.workshop.repair.domain.model.RepairTicket;
import com.workshop.repair.domain.model.Technician;
import com.workshop.repair.domain.model.TicketPriority;
import com.workshop.repair.domain.model.TicketStatus;
import com.workshop.repair.domain.repository.TechnicianRepository;
import com.workshop.repair.domain.repository.TicketRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

@Component
public class DemoDataInitializer implements ApplicationRunner {

    private final TechnicianRepository technicianRepository;
    private final TicketRepository ticketRepository;
    private final TicketApplicationService ticketApplicationService;
    private final TransactionTemplate transactionTemplate;

    public DemoDataInitializer(
            TechnicianRepository technicianRepository,
            TicketRepository ticketRepository,
            TicketApplicationService ticketApplicationService,
            PlatformTransactionManager transactionManager
    ) {
        this.technicianRepository = technicianRepository;
        this.ticketRepository = ticketRepository;
        this.ticketApplicationService = ticketApplicationService;
        this.transactionTemplate = new TransactionTemplate(transactionManager);
    }

    @Override
    public void run(ApplicationArguments args) {
        transactionTemplate.executeWithoutResult(txStatus -> {
            if (technicianRepository.findAll().isEmpty()) {
                technicianRepository.save(new Technician(1L, "Alexey Petrov", "Laptops and Smartphones"));
                technicianRepository.save(new Technician(2L, "Maria Ivanova", "Consoles and Audio"));
            }

            if (ticketRepository.findAll().isEmpty()) {
                ticketApplicationService.createTicket(
                        "MacBook Pro 14",
                        "Battery drains rapidly and laptop shuts down at 30%",
                        TicketPriority.URGENT
                );

                RepairTicket consoleTicket = ticketApplicationService.createTicket(
                        "PlayStation 5",
                        "No HDMI signal output on TV",
                        TicketPriority.NORMAL
                );
                ticketApplicationService.changeStatus(consoleTicket.id(), TicketStatus.IN_PROGRESS, 1L, null);

                RepairTicket headphonesTicket = ticketApplicationService.createTicket(
                        "Sony WH-1000XM5",
                        "Crackling sound in the left earcup",
                        TicketPriority.NORMAL
                );
                ticketApplicationService.changeStatus(headphonesTicket.id(), TicketStatus.IN_PROGRESS, 2L, null);
                ticketApplicationService.changeStatus(
                        headphonesTicket.id(),
                        TicketStatus.READY,
                        null,
                        "Replaced left speaker driver and verified ANC calibration"
                );
            }
        });
    }
}
