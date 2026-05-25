package com.example.bai1_ss8.model.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime timeStamp;
    private String action;
    @Column(columnDefinition = "TEXT")
    private String detail;

    public void setTimestamp(LocalDateTime now) {
    }

    public void setUsername(String username) {
    }
}
