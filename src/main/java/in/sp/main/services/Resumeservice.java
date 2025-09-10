package in.sp.main.services;

import java.io.File;
import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import in.sp.main.entities.Resume;
import in.sp.main.repo.Resumerepo;

@Service
public class Resumeservice {


	@Autowired
	private Resumerepo resumerepo;
	public Resume add_resume(Resume resume) {
		return resumerepo.save(resume);
		
	}
	public List<Resume> allresume(){
		return resumerepo.findAll();
	}
	public Optional<Resume> getOptional(int id ){
		return resumerepo.findById(id);
	}
	public void  deleVoid(int id ) {
	   resumerepo.deleteById(id);
	}
	
	public Resume updateFile(int id, MultipartFile file) {
	    try {
	        Optional<Resume> optional = resumerepo.findById(id);
	        if (optional.isEmpty()) throw new RuntimeException("Resume not found");

	        Resume resume = optional.get();

	       
	        String uploadDir = System.getProperty("user.dir") + "/uploads/resumes/";
	        File dir = new File(uploadDir);
	        if (!dir.exists()) dir.mkdirs();

	        String filePath = uploadDir + System.currentTimeMillis() + "_" + file.getOriginalFilename();
	        file.transferTo(new File(filePath));

	        
	        resume.setFilename(file.getOriginalFilename());
	        resume.setFiletype(file.getContentType());
	        resume.setFilePath(filePath);

	        return resumerepo.save(resume);

	    } catch (Exception e) {
	        throw new RuntimeException("Resume update failed: " + e.getMessage());
	    }
	}

	public Resume uploadFile(MultipartFile file) {
	    try {
	        if (!"application/pdf".equalsIgnoreCase(file.getContentType())) {
	            throw new RuntimeException("Only PDF files are supported");
	        }

	        String uploadDir = System.getProperty("user.dir") + "/uploads/resumes/";
	        File dir = new File(uploadDir);
	        if (!dir.exists()) dir.mkdirs();

	        String filePath = uploadDir + System.currentTimeMillis() + "_" + file.getOriginalFilename();
	        file.transferTo(new File(filePath));

	        Resume resume = new Resume();
	        resume.setFilename(file.getOriginalFilename());
	        resume.setFilePath(filePath);
	        resume.setFiletype(file.getContentType());

	        return resumerepo.save(resume);

	    } catch (Exception e) {
	        throw new RuntimeException("File upload failed: " + e.getMessage());
	    }
	}

	
	}

	
		 

