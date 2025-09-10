package in.sp.main.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import in.sp.main.entities.User;
import in.sp.main.entities.Userinfo;
import in.sp.main.repo.Userrepo;

@Service
public class Userservice implements UserDetailsService {
	@Autowired
	private Userrepo userrepo;
	@Autowired
	private PasswordEncoder passwordEncoder;
	public User add_user(User user) {
		if(userrepo.existsByUsername(user.getUsername())) {
			throw new RuntimeException("already usename exist make it more unique");
		}
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		return userrepo.save(user);
		
	}
	public List<User> pagination(Pageable pageable){
		return userrepo.findAll(pageable).getContent();
		
	}
	public List<User> allUsers(){
		return userrepo.findAll();
	}
	public Optional<User> getOptional(int id ){
		return userrepo.findById(id);
	}
	public void  deleVoid(int id ) {
	   userrepo.deleteById(id);
	}
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userrepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
		
		return new Userinfo(user);
	}

}
