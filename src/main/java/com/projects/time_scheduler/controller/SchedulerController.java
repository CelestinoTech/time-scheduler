package com.projects.time_scheduler.controller;

import com.projects.time_scheduler.infrastructure.entity.Scheduler;
import com.projects.time_scheduler.services.SchedulerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/scheduler")
public class SchedulerController {

    private final SchedulerService schedulerService;

    @PostMapping
    public ResponseEntity<Scheduler> saveAppointment(@RequestBody Scheduler scheduler){
        return ResponseEntity.ok()
                .body(schedulerService.schedulerSave(scheduler));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAppointment(
            @RequestParam String customer,
            @RequestParam LocalDateTime scheduledDateTime
    ){
        schedulerService.deleteScheduler(customer, scheduledDateTime);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Scheduler>> searchDayScheduler(
            @RequestParam LocalDate date
    ){
        return ResponseEntity.ok()
                .body(schedulerService.searchScheduleDay(date));
    }

    @PutMapping
    public ResponseEntity<Scheduler> changeScheduling(
            @RequestBody Scheduler scheduler,
            @RequestParam String customer,
            @RequestParam LocalDateTime scheduledDateTime
    ){
        return ResponseEntity.accepted()
                .body(schedulerService.changeScheduling(
                        scheduler,
                        customer,
                        scheduledDateTime
                ));
    }
}