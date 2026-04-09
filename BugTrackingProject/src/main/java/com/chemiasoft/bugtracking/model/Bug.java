package com.chemiasoft.bugtracking.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.chemiasoft.bugtracking.utility.Priority;
import com.chemiasoft.bugtracking.utility.Status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bug {

    @Id                                              
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bugId")
    private Long bugId;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")  
    private String description;

    @Enumerated(EnumType.STRING)                      
    @Column(name = "priority", nullable = false)
    private Priority priority;

    @Enumerated(EnumType.STRING)                      
    @Column(name = "status", nullable = false)
    private Status status;

    @CreationTimestamp
    @Column(name = "issuedDate", updatable = false)   
    private LocalDateTime issuedDate;

    @UpdateTimestamp
    @Column(name = "lastUpdated")                     
    private LocalDateTime lastUpdated;

    @ManyToOne(fetch = FetchType.LAZY)              
    @JoinColumn(name = "projectId", nullable = false)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId", nullable = false)
    private User user;
  
}