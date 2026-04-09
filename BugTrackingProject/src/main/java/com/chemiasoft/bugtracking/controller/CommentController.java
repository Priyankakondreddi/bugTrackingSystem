package com.chemiasoft.bugtracking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chemiasoft.bugtracking.exception.BadResponseException;
import com.chemiasoft.bugtracking.model.Comment;
import com.chemiasoft.bugtracking.responsedto.CommentResponseDto;
import com.chemiasoft.bugtracking.serviceimpl.CommentService;
import com.chemiasoft.bugtracking.utility.StatusCodes;

@RestController
@RequestMapping("/comments")
@CrossOrigin(origins="http://localhost:4200")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // CREATE COMMENT
    @PostMapping("/create")
    public ResponseEntity<CommentResponseDto> createComment(@RequestBody Comment comment) {
    	System.out.println(comment.toString());
         Comment commentSaved = commentService.createComment(comment);
         if(commentSaved==null) {
        	 throw new BadResponseException("failed to save bug wiht id:"+comment.getId());
         }
         return ResponseEntity.ok(new CommentResponseDto("saved bug successfully",200,StatusCodes.SUCCESS,commentSaved));
    }

    // UPDATE COMMENT
    @PutMapping("/update/{id}")
    public ResponseEntity<CommentResponseDto> updateComment(@PathVariable Long id, @RequestBody Comment comment) {
         Comment updateComment = commentService.updateComment(id, comment);
         if(updateComment==null) {
        	 throw new BadResponseException("failed to save bug wiht id:"+id);
         }
         return ResponseEntity.ok(new CommentResponseDto("saved bug successfully",200,StatusCodes.SUCCESS,updateComment));
    }

    // GET ONE COMMENT
    @GetMapping("/{id}")
    public ResponseEntity<CommentResponseDto> getComment(@PathVariable Long id) {
         Comment comment = commentService.getComment(id);
         if(comment==null) {
        	 throw new BadResponseException("failed to save bug wiht id:"+id);
         }
         return ResponseEntity.ok(new CommentResponseDto("saved bug successfully",200,StatusCodes.SUCCESS,comment));
    }

    // GET ALL COMMENTS
    @GetMapping("/all")
    public ResponseEntity<CommentResponseDto> getAllComments() {
         List<Comment> allComments = commentService.getAllComments();
         return ResponseEntity.ok(new CommentResponseDto("saved bug successfully",200,StatusCodes.SUCCESS,allComments));
    }
}