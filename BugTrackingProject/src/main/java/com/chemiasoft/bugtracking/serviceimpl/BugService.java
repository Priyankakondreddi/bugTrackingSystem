package com.chemiasoft.bugtracking.serviceimpl;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chemiasoft.bugtracking.exception.EntityNotFoundException;
import com.chemiasoft.bugtracking.exception.InvalidDetailsException;
import com.chemiasoft.bugtracking.exception.ResourceNotFoundException;
import com.chemiasoft.bugtracking.model.Bug;
import com.chemiasoft.bugtracking.model.Project;
import com.chemiasoft.bugtracking.model.User;
import com.chemiasoft.bugtracking.repository.BugRepository;
import com.chemiasoft.bugtracking.repository.ProjectRepo;
import com.chemiasoft.bugtracking.repository.UserRepository;
import com.chemiasoft.bugtracking.service.BugServiceInterface;
import com.chemiasoft.bugtracking.utility.Priority;
import com.chemiasoft.bugtracking.utility.Role;
import com.chemiasoft.bugtracking.utility.Status;

@Service
public class BugService implements BugServiceInterface {

	@Autowired
    private  BugRepository bugRepo;
	@Autowired
    private  UserRepository userRepo;
	@Autowired
	private ProjectRepo projectRepo;

    @Override
    public Bug reportBug(Bug bug) {

        if (bug == null) {
            throw new IllegalArgumentException("Received Empty Bug Object");
        }

        if (bug.getProject() == null || bug.getUser() == null ||
            bug.getPriority() == null || bug.getStatus() == null) {

            throw new InvalidDetailsException("Invalid bug details");
        }
     // Safe retrieval of user
        User user = userRepo.findById(bug.getUser().getUserId())
                            .orElseThrow(() -> new EntityNotFoundException(
                                "No account found with email: " + bug.getUser().getEmail()
                            ));
        Project project = projectRepo.findById(bug.getProject().getProjectId())
                .orElseThrow(() -> new EntityNotFoundException(
                    "No Project found " + bug.getProject().getProjectTitle()
                ));
        // Check user is active and not a TESTER
        if (!user.getUserActive() || user.getRole() == Role.DEVELOPER) {
            throw new IllegalArgumentException("User is not allowed to report bugs");
        }

        // Set user from DB to avoid detached entity issues  
        bug.setUser(user);
        bug.setProject(project);
        System.out.println(bug.toString());

        return bugRepo.save(bug);
    }

    @Override
    public Bug updateBugStatus(Long id, Status status) {
        Bug bug = getBug(id);
        bug.setStatus(status);
        return bugRepo.save(bug);
    }

    @Override
    public Bug updateBugPriority(Long id, Priority priority) {
        Bug bug = getBug(id);
        bug.setPriority(priority);
        return bugRepo.save(bug);
    }

    @Override
    public Bug updateBug(Bug bug) {

        if (bug == null) {
            throw new IllegalArgumentException("Received Empty Bug Object");
        }

        Bug existingBug = getBug(bug.getBugId());

        existingBug.setStatus(bug.getStatus());
        existingBug.setDescription(bug.getDescription());
        existingBug.setPriority(bug.getPriority());
        existingBug.setUser(bug.getUser());
        existingBug.setProject(bug.getProject());

        return bugRepo.save(existingBug);
    }

    @Override
    public Bug getBug(Long id) {
        return bugRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Bug not found with id: " + id));
    }

    @Override
    public List<Bug> getAllBugs() {
    	
         List<Bug> allBugs= bugRepo.findAll();
         if(allBugs.isEmpty()) {
        	 throw new ResourceNotFoundException("No Bug found");
         }
         return allBugs;
    }
}