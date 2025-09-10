package in.sp.main.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entities.User;
import in.sp.main.services.Jwtservice;
import in.sp.main.services.Userservice;

@RestController
@RequestMapping("/user")
public class Usercontroller {
	@Autowired
	private Userservice userservice;
	@Autowired
	private Jwtservice jwtservice;
	@Autowired
	private AuthenticationManager authenticationManager;

	 @PostMapping("/add")
	 
	public ResponseEntity<?> create_user(@RequestBody User user){
		 if(user.getUsername() == null || user.getUsername().isBlank() ||
		            user.getPassword() == null || user.getPassword().isBlank() ||
		            user.getEmail() == null || user.getEmail().isBlank() ||
		            user.getRoles() == null || user.getRoles().isBlank()) {
			 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("please fill all the fields properly!!");
		 }
		User validUser= userservice.add_user(user);
		 
		return ResponseEntity.status(HttpStatus.CREATED).body(validUser);
		
		 
	}
	 @PostMapping("/login")
	 public String auth_login(@RequestBody User user) {
		 Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
		if(authentication.isAuthenticated()) {
			return jwtservice.generateToken(user.getUsername());
		}
		else {
			
			throw new UsernameNotFoundException("Password or Username is incorrect");
		}
		 
		 
	 }
	 @PreAuthorize("hasAuthority('ROLE_ADMIN')")
	 @GetMapping("/all")
	 public List<User> getAllUsers(){
		 return userservice.allUsers();
		 
	 }
	 @GetMapping("/{id}")
	 @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
	 public ResponseEntity<?> getuser(@PathVariable int id ){
               Optional<User> user= userservice.getOptional(id);
               if(!user.isPresent()) {
            	   return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User with this id is not present ");
               }
       
            	return ResponseEntity.ok().body(user.get());
               
		   
	 }
	 @PutMapping("/update/{id}")
	 @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
	 public ResponseEntity<?> update(@PathVariable int id,@RequestBody User updatedUser){
		  Optional<User> optional= userservice.getOptional(id);
		  if(optional.isEmpty()) {
			  return ResponseEntity.status(HttpStatus.NOT_FOUND).body("invalid User");
		  }
		  User existUser=optional.get();
		   existUser.setUsername(updatedUser.getUsername());
		   existUser.setEmail(updatedUser.getEmail());
		   existUser.setPassword(updatedUser.getPassword());
		   existUser.setRoles(updatedUser.getRoles());
		   
		   
		 User validUser = userservice.add_user(existUser);
		 return ResponseEntity.status(HttpStatus.CREATED).body(validUser);
		  
		  
		 
	 }
	 @GetMapping("/pagination/{page}/{size}")
	 @PreAuthorize("hasAuthority('ROLE_ADMIN')")
	 public List<User> pagination(@PathVariable int page,@PathVariable int size){
		  return userservice.pagination(PageRequest.of(page, size));
		 
	 }
	 
	 @DeleteMapping("/delete/{id}")
	 @PreAuthorize("hasAuthority('ROLE_ADMIN')")
	 public  ResponseEntity<String >  delete(@PathVariable int id ) {
		 
	userservice.deleVoid(id);
	return ResponseEntity.ok("user deleted with this id "+id);
	 }
	 
	
	
}
