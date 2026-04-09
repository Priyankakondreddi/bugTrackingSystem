package com.chemiasoft.bugtracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chemiasoft.bugtracking.model.AssignedBug;
import com.chemiasoft.bugtracking.model.User;

@Repository
public interface AssignedBugRepository extends JpaRepository<AssignedBug, Long>{
	 boolean existsByUser(User user);
}
