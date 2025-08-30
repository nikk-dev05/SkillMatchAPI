package in.sp.main.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entities.User;



@Repository
public interface Userrepo extends JpaRepository<User, Integer> {
	Optional<User>  findByUsername(String username);
	boolean  existsByUsername(String username);
	

}
