package com.projects.time_scheduler.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "scheduler")
public class Scheduler {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Variáveis do Projeto
    private String service;
    private LocalDateTime scheduledDateTime;
    private String professional;
    private String customer;
    private String customerPhone;
    private LocalDateTime createdAt = LocalDateTime.now();
}