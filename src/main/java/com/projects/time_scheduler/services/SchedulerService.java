package com.projects.time_scheduler.services;

import com.projects.time_scheduler.infrastructure.entity.Scheduler;
import com.projects.time_scheduler.repository.SchedulerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class SchedulerService {

    private final SchedulerRepository schedulerRepository;

    public Scheduler schedulerSave(Scheduler scheduler){

        LocalDateTime scheduledDateTime = scheduler.getScheduledDateTime();
        LocalDateTime endDateTime = scheduledDateTime.plusHours(1);

        Scheduler scheduled = schedulerRepository
                .findByServiceAndScheduledDateTimeBetween(
                        scheduler.getService(),
                        scheduledDateTime,
                        endDateTime
                );

        if (Objects.nonNull(scheduled)){
            throw new RuntimeException("Schedule Filled");
        }

        return schedulerRepository.save(scheduler);
    }

    public void deleteScheduler(String customer, LocalDateTime scheduledDateTime){
        schedulerRepository.deleteByScheduledDateTimeAndCustomer(
                scheduledDateTime,
                customer
        );
    }

    public List<Scheduler> searchScheduleDay(LocalDate date){
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23,59,59);

        return schedulerRepository.findByScheduledDateTimeBetween(
                startOfDay,
                endOfDay
        );
    }

    public Scheduler changeScheduling(
            Scheduler scheduler,
            String customer,
            LocalDateTime scheduledDateTime
    ){
        Scheduler scheduled = schedulerRepository
                .findByScheduledDateTimeAndCustomer(
                        scheduledDateTime,
                        customer
                );

        if (Objects.isNull(scheduled)) {
            throw new RuntimeException("Schedule not Filled");
        }

        scheduled.setId(scheduler.getId());

        return schedulerRepository.save(scheduled);
    }
}