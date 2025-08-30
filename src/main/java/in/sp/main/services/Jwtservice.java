package in.sp.main.services;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service 
public class Jwtservice {
	private final String secretKey="!@@###TFERGHTYJHTYUYUKUIIUTYRSHGGFGFGFGFGFFDFD$@$@##$#%%$$%^$^%&&^^&^&*&*&&*&*&*&UUYYTHTGRRERRE$#$%T$%$T";
	
	public String generateToken(String username) {
		Map<String, Object> claims= new HashMap<>();
		return Jwts.builder()
				.setClaims(claims)
				.setSubject(username)
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
				.signWith(getSignKey(),SignatureAlgorithm.HS256)
				.compact();
	}
	public Key getSignKey() {
		
		return Keys.hmacShaKeyFor(secretKey.getBytes());
	}
	public Claims extractAllClaims(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(getSignKey())
				.build()
				.parseClaimsJws(token)
				.getBody();
	}
	public String extractUsername(String token) {
		return extractAllClaims(token).getSubject();
	}
	public Date extractDate(String token) {
		return extractAllClaims(token).getExpiration();
	}
	public boolean isTokenExpire(String token) {
		return extractDate(token).before(new Date());
	}
	public boolean validateToken(String token,UserDetails userDetails) {
	
		 final String username=extractUsername(token);
		  return (username.equals(userDetails.getUsername())&& !isTokenExpire(token));
	}
	

}
