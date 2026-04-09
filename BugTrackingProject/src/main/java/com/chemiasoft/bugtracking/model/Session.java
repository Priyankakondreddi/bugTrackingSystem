
package com.chemiasoft.bugtracking.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
public class Session {
	@Id
	@Column(name="sessionId")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long sessionId;
	
	@ManyToOne 
	@JoinColumn(name = "userId")
	private User user;  
	
	@CreationTimestamp
	@Column(name="LoginTime",updatable=false)
	private LocalDateTime LoginTime;
	
	@Column(name="LogoutTime")
	private LocalDateTime LogoutTime;
	
	@Column(name="lastActivityTime")
    private LocalDateTime lastActivityTime;
	
	@Column(name = "isActive", nullable = false)
    private Boolean isActive = true; 
	
}
