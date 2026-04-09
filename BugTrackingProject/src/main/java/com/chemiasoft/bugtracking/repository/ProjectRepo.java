package com.chemiasoft.bugtracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chemiasoft.bugtracking.model.Project;

@Repository
public interface ProjectRepo extends JpaRepository<Project, Long> {

}
