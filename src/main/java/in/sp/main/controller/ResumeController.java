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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import in.sp.main.entities.Resume;
import in.sp.main.services.Resumeservice;

@RestController
@RequestMapping("/resume")
public class ResumeController {

	@Autowired
	private Resumeservice resumeservice;

	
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
	 public ResponseEntity<?> updateResume(@PathVariable int id, @RequestParam("resume") MultipartFile file) {
	     try {
	         Optional<Resume> optional = resumeservice.getOptional(id);
	         if (optional.isEmpty()) {
	             return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Resume with this ID not found");
	         }

	         Resume updatedResume = resumeservice.updateFile(id, file); 
	         return ResponseEntity.status(HttpStatus.OK)
	                 .body("Resume updated successfully: " + updatedResume.getFilename());

	     } catch (Exception e) {
	         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                 .body("Resume update failed: " + e.getMessage());
	     }
	 }

	 
	 @DeleteMapping("/delete/{id}")
	 public  ResponseEntity<String >  delete(@PathVariable int id ) {
		 
	resumeservice.deleVoid(id);
	return ResponseEntity.ok("Resume deleted with this id "+id);
	 }
	 @PostMapping("/upload")
	 @PreAuthorize("hasAuthority('ROLE_USER')")
	 public ResponseEntity<?> uploadResume(@RequestParam("resume") MultipartFile file) {
	     try {
	         if (file.getSize() > 100 * 1024) {  
	             return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("File is too large !!!");
	         }

	       
	         Resume savedResume = resumeservice.uploadFile(file);

	         return ResponseEntity.status(HttpStatus.CREATED)
	                 .body("Resume uploaded successfully: " + savedResume.getFilename());
	     } catch (Exception e) {
	         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                 .body("File upload failed: " + e.getMessage());
	     }
	 }



	 
}
