package in.sp.main.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}
