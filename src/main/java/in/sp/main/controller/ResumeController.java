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

import in.sp.main.entities.Resume;
import in.sp.main.services.Resumeservice;

@RestController
@RequestMapping("/resume")
public class ResumeController {

	@Autowired
	private Resumeservice resumeservice;

	 @PostMapping("/add")
	 @PreAuthorize("hasAuthority('ROLE_USER')")
	public ResponseEntity<?> create_resume(@RequestBody Resume resume){
		 if(resume.getSkills() == null || resume.getSkills().isBlank() ||
		            resume.getEducation() == null || resume.getEducation().isBlank() ||
		            resume.getExperience() == null || resume.getExperience().isBlank() 
		          ) {
			 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("please fill all the fields properly!!");
		 }
		Resume validresume= resumeservice.add_resume(resume);
		 
		return ResponseEntity.status(HttpStatus.CREATED).body(validresume);
		
		 
	}
	 @GetMapping("/all")
	 @PreAuthorize("hasAuthority('ROLE_ADMIN')")
	 public List<Resume> getAlljobs(){
		 return resumeservice.allresume();
		 
	 }
	 @GetMapping("/{id}")
	 @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
	 public ResponseEntity<?> getresume(@PathVariable int id ){
               Optional<Resume> resume= resumeservice.getOptional(id);
               if(!resume.isPresent()) {
            	   return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Resume  with this id is not present ");
               }
       
            	return ResponseEntity.ok().body(resume.get());
               
		   
	 }
	 @PutMapping("/update/{id}")
	 @PreAuthorize("hasAuthority('ROLE_USER')")
	 public ResponseEntity<?> update(@PathVariable int id,@RequestBody Resume updatedresume){
		  Optional<Resume> optional= resumeservice.getOptional(id);
		  if(optional.isEmpty()) {
			  return ResponseEntity.status(HttpStatus.NOT_FOUND).body("invalid resume");
		  }
		  Resume existresume=optional.get();
		   existresume.setSkills(updatedresume.getSkills());
		   existresume.setEducation(updatedresume.getEducation());
		   existresume.setExperience(updatedresume.getExperience());
		 
		   
		   
		Resume validresume= resumeservice.add_resume(existresume);
		 return ResponseEntity.status(HttpStatus.CREATED).body(validresume);
		  
		  
		 
	 }
	 
	 @DeleteMapping("/delete/{id}")
	 public  ResponseEntity<String >  delete(@PathVariable int id ) {
		 
	resumeservice.deleVoid(id);
	return ResponseEntity.ok("Resume deleted with this id "+id);
	 }
	 
}
