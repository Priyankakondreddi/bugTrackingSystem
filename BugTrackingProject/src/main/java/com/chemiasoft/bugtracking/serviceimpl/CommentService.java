package com.chemiasoft.bugtracking.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chemiasoft.bugtracking.exception.EntityNotFoundException;
import com.chemiasoft.bugtracking.exception.ResourceNotFoundException;
import com.chemiasoft.bugtracking.model.Bug;
import com.chemiasoft.bugtracking.model.Comment;
import com.chemiasoft.bugtracking.model.User;
import com.chemiasoft.bugtracking.repository.BugRepository;
import com.chemiasoft.bugtracking.repository.CommentRepository;
import com.chemiasoft.bugtracking.repository.UserRepository;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private BugRepository bugRepo;
    
    // CREATE COMMENT
    public Comment createComment(Comment comment) {
    	
    	if(comment==null || comment.getBug()==null || comment.getUser().getUserId()==null) {
            throw new IllegalArgumentException("Received Empty Bug Object");
    	}
    	  User user = userRepo.findById(comment.getUser().getUserId())
                  .orElseThrow(() -> new EntityNotFoundException(
                      "No user found with email: " + comment.getUser().getEmail()
                  ));
    	  Bug bug = bugRepo.findById(comment.getBug().getBugId())
                  .orElseThrow(() -> new EntityNotFoundException(
                      "No bug found with id: " + comment.getBug().getBugId()
                  ));
    	  comment.setBug(bug);
    	  comment.setUser(user);
        return commentRepository.save(comment);
    }


    // UPDATE COMMENT
    public Comment updateComment(Long id, Comment comment) {

    	Comment existing = commentRepository
    	        .findById(id)
    	        .orElseThrow(() -> new EntityNotFoundException("Comment not found"));

        existing.setMessage(comment.getMessage());

        return commentRepository.save(existing);
    }


    // GET ONE COMMENT
    public Comment getComment(Long id) {
        return commentRepository.findById(id)
        		                .orElseThrow(() -> new EntityNotFoundException("Comment not found"));
    }


    // GET ALL COMMENTS
    public List<Comment> getAllComments() {
			List<Comment> allComments = commentRepository.findAll();
			if(allComments.isEmpty()) {
				throw new ResourceNotFoundException("No comments found");
		}
			return allComments;
    }

}
