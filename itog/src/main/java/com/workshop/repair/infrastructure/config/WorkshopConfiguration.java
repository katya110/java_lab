package com.workshop.repair.infrastructure.config;

import com.workshop.repair.application.SlaSettings;
import com.workshop.repair.application.TicketApplicationService;
import com.workshop.repair.application.WorkloadReportService;
import com.workshop.repair.domain.repository.TechnicianRepository;
import com.workshop.repair.domain.repository.TicketRepository;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.Duration;

@Configuration
@EnableConfigurationProperties(SlaProperties.class)
public class WorkshopConfiguration {

    @Bean
    public Clock clock() {
        return Clock.tick(Clock.systemUTC(), Duration.ofNanos(1000));
    }

    @Bean
    public SlaSettings slaSettings(SlaProperties slaProperties) {
        return new SlaSettings(slaProperties.getNormal(), slaProperties.getUrgent());
    }

    @Bean
    public TicketApplicationService ticketApplicationService(
            TicketRepository ticketRepository,
            TechnicianRepository technicianRepository,
            Clock clock,
            SlaSettings slaSettings
    ) {
        return new TicketApplicationService(ticketRepository, technicianRepository, clock, slaSettings);
    }

    @Bean
    public WorkloadReportService workloadReportService(
            TicketRepository ticketRepository,
            Clock clock
    ) {
        return new WorkloadReportService(ticketRepository, clock);
    }
}
