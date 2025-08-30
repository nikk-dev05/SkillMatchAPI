package in.sp.main.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entities.job;
import in.sp.main.repo.Jobrepo;


@Service
public class Jobservice {

	
	@Autowired
	private Jobrepo jobrepo;
	public job add_job(job jobs) {
		return jobrepo.save(jobs);
		
	}
	public List<job> alljobs(){
		return jobrepo.findAll();
	}
	public Optional<job> getOptional(int id ){
		return jobrepo.findById(id);
	}
	public void  deleVoid(int id ) {
	   jobrepo.deleteById(id);
	}
}
