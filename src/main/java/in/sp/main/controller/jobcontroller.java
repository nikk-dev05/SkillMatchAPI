package in.sp.main.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entities.job;
import in.sp.main.services.Jobservice;


@RestController
@RequestMapping("/jobs")
public class jobcontroller {

	@Autowired
	private Jobservice jobservice;

	 @PostMapping("/add")
	 @PreAuthorize("hasAuthority('ROLE_ADMIN')")
	public ResponseEntity<?> create_job(@RequestBody job jobs){
		 if(jobs.getTitle() == null || jobs.getTitle().isBlank() ||
		            jobs.getDescription() == null || jobs.getDescription().isBlank() ||
		            jobs.getCompany() == null || jobs.getCompany().isBlank() ||
		            jobs.getRequiredSkills() == null || jobs.getRequiredSkills().isBlank()) {
			 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("please fill all the fields properly!!");
		 }
		job validjob= jobservice.add_job(jobs);
		 
		return ResponseEntity.status(HttpStatus.CREATED).body(validjob);
		
		 
	}
	 @GetMapping("/all")
	 @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
	 public List<job> getAlljobs(){
		 return jobservice.alljobs();
		 
	 }
	 @GetMapping("/{id}")
	 @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
	 public ResponseEntity<?> getjob(@PathVariable int id ){
               Optional<job> jobs= jobservice.getOptional(id);
               if(!jobs.isPresent()) {
            	   return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Jobs  with this id is not present ");
               }
       
            	return ResponseEntity.ok().body(jobs.get());
               
		   
	 }
	 @PutMapping("/update/{id}")
	 @PreAuthorize("hasAuthority('ROLE_ADMIN')")
	 public ResponseEntity<?> update(@PathVariable int id,@RequestBody job updatedjobs){
		  Optional<job> optional= jobservice.getOptional(id);
		  if(optional.isEmpty()) {
			  return ResponseEntity.status(HttpStatus.NOT_FOUND).body("invalid job");
		  }
		  job existjobs=optional.get();
		   existjobs.setTitle(updatedjobs.getTitle());
		   existjobs.setDescription(updatedjobs.getDescription());
		   existjobs.setCompany(updatedjobs.getCompany());
		   existjobs.setRequiredSkills(updatedjobs.getRequiredSkills());
		   
		   
		job validjob= jobservice.add_job(existjobs);
		 return ResponseEntity.status(HttpStatus.CREATED).body(validjob);
		  
		  
		 
	 }
	 
	 @DeleteMapping("/delete/{id}")
	 @PreAuthorize("hasAuthority('ROLE_ADMIN')")
	 public  ResponseEntity<String >  delete(@PathVariable int id ) {
		 
	jobservice.deleVoid(id);
	return ResponseEntity.ok("Job deleted with this id "+id);
	 }
	 
	
}
