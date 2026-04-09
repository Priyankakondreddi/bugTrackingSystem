package com.chemiasoft.bugtracking.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chemiasoft.bugtracking.exception.EntityNotFoundException;
import com.chemiasoft.bugtracking.exception.InvalidDetailsException;
import com.chemiasoft.bugtracking.exception.ResourceNotFoundException;
import com.chemiasoft.bugtracking.model.AssignedBug;
import com.chemiasoft.bugtracking.repository.AssignedBugRepository;
import com.chemiasoft.bugtracking.repository.BugRepository;

@Service
public class AssignedBugService {

    @Autowired
    private AssignedBugRepository assignedBugRepo;

    @Autowired
    private BugRepository bugRepo;

    public AssignedBug assignBug(AssignedBug bug) {

        if (bug == null) {
            throw new IllegalArgumentException("AssignedBug object cannot be null");
        }

        if (bug.getUser() == null || bug.getBug() == null || bug.getComment() == null) {
            throw new InvalidDetailsException("Invalid details");
        }

        bugRepo.findById(bug.getBug().getBugId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No bug found with id: " + bug.getBug().getBugId()));

        return assignedBugRepo.save(bug);
    }

    public AssignedBug updateBug(AssignedBug bug) {

        if (bug == null) {
            throw new IllegalArgumentException("Received an Empty object");
        }

        AssignedBug existingBug = assignedBugRepo.findById(bug.getTaskId())
                .orElseThrow(() -> new EntityNotFoundException("Assigned task not found"));

        existingBug.setComment(bug.getComment());
        existingBug.setBug(bug.getBug());
        existingBug.setUser(bug.getUser());

        return assignedBugRepo.save(existingBug);
    }

    public AssignedBug getAssignedBug(Long id) {
        return assignedBugRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Assigned task not found"));
    }

    public List<AssignedBug> getAllAssignedBugs() {

        List<AssignedBug> allBugs = assignedBugRepo.findAll();

        if (allBugs.isEmpty()) {
            throw new ResourceNotFoundException("No such task found");
        }

        return allBugs;
    }
}
