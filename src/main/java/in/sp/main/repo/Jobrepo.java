package in.sp.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entities.job;

@Repository
public interface Jobrepo extends JpaRepository<job, Integer> {

}
