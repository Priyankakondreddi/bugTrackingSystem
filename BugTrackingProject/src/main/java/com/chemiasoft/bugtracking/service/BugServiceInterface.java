package com.chemiasoft.bugtracking.service;

import java.util.List;

import com.chemiasoft.bugtracking.model.Bug;
import com.chemiasoft.bugtracking.utility.Priority;
import com.chemiasoft.bugtracking.utility.Status;

public interface BugServiceInterface {
		 Bug reportBug(Bug bug);
		 Bug updateBug(Bug bug);
		 List<Bug> getAllBugs();
		 Bug getBug(Long id);
		 Bug updateBugStatus(Long id, Status status);
		 Bug updateBugPriority(Long id,Priority priority);
}
