package com.projects.time_scheduler.repository;

import com.projects.time_scheduler.infrastructure.entity.Scheduler;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SchedulerRepository extends JpaRepository<Scheduler, Long> {

    Scheduler findByServiceAndScheduledDateTimeBetween(
            String service,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime
    );

    @Transactional
    void deleteByScheduledDateTimeAndCustomer(
            LocalDateTime scheduledDateTime,
            String customer
    );

    List<Scheduler> findByScheduledDateTimeBetween(
            LocalDateTime startDateTime,
            LocalDateTime endDateTime
    );

    Scheduler findByScheduledDateTimeAndCustomer(
            LocalDateTime scheduledDateTime,
            String customer
    );
}