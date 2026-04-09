package com.chemiasoft.bugtracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chemiasoft.bugtracking.model.Session;

@Repository
public interface UserSessionRepo extends JpaRepository<Session, Long> {
	
}
