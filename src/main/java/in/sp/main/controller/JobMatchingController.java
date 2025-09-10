package in.sp.main.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entities.Resume;
import in.sp.main.services.Jobmatching;
import in.sp.main.services.Resumeservice;

@RestController
@RequestMapping("/matching")
public class JobMatchingController {

	 @Autowired
	    private Resumeservice resumeservice;

	    @Autowired
	    private Jobmatching matchingService;

	    @GetMapping("/resume/{resumeId}")
	    @PreAuthorize("hasAuthority('ROLE_USER')")
	    public ResponseEntity<?> matchJobs(@PathVariable int resumeId) {
	        Optional<Resume> resumeOpt = resumeservice.getOptional(resumeId);

	        if(!resumeOpt.isPresent()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body("Resume with this ID not found");
	        }

	        Resume resume = resumeOpt.get();
	        List<Map<String, Object>> matchedJobs = matchingService.matchJobsWithResume(resume);

	        return ResponseEntity.ok(matchedJobs);
	    }
}
