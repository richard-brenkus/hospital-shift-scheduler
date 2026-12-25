package com.richardbrenkus.hospitalshiftscheduler.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "send_reminder_task")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SendReminderTask {

    public static final Long SINGLETON_ID = 1L;

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private Long id = SINGLETON_ID;

    @Version
    @Column(nullable = false)
    private Long version;

    private boolean isActive;

    /**
     * Distinguishes an explicit administrator cancellation from the natural
     * completion of all configured reminder occurrences. An inactive task may
     * still have committed outbox jobs that must be delivered.
     */
    @Column(name = "disabled_by_admin", nullable = false)
    private boolean disabledByAdmin;

    private Instant startSendingTime;
    private Instant creationTime;
    private int frequencyInDays;
    private int repetitions;
    private LocalDate finalRequestSubmissionDate;
    private int counter;
}
