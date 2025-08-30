package in.sp.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entities.Resume;

@Repository
public interface Resumerepo extends JpaRepository<Resume, Integer> {
	

}
