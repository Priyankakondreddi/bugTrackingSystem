package com.chemiasoft.bugtracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chemiasoft.bugtracking.model.Comment;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

}
