package com.ishita.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Component
public class JwtProvider {

	private static JwtProvider instance;
	private SecretKey key;

	@Autowired
	private JwtConstant jwtConstant;

	@Autowired
	public JwtProvider(JwtConstant jwtConstant) {
		this.jwtConstant = jwtConstant;
        this.key = Keys.hmacShaKeyFor(
                jwtConstant.getSecretKey().getBytes(java.nio.charset.StandardCharsets.UTF_8)
        );
		instance = this;
	}

	public String generateToken(Authentication auth) {
		Collection<? extends GrantedAuthority> authorities = auth.getAuthorities();
	    String roles = populateAuthorities(authorities);

		String jwt=Jwts.builder()
				.setIssuedAt(new Date())
				.setExpiration(new Date(new Date().getTime()+86400000))
				.claim("email",auth.getName())
				.claim("authorities", roles)
				.signWith(key)
				.compact();
		return jwt;

	}

	public static String generateToken(Authentication auth, JwtProvider provider) {
		return provider.generateToken(auth);
	}

	public String getEmailFromJwtToken(String jwt) {
		jwt=jwt.substring(7);

		Claims claims=Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(jwt).getBody();
		String email=String.valueOf(claims.get("email"));

		return email;
	}

	public static String getEmailFromJwtTokenStatic(String jwt) {
		if(instance != null) {
			return instance.getEmailFromJwtToken(jwt);
		}
		return null;
	}

	public static String populateAuthorities(Collection<? extends GrantedAuthority> collection) {
		Set<String> auths=new HashSet<>();

		for(GrantedAuthority authority:collection) {
			auths.add(authority.getAuthority());
		}
		return String.join(",",auths);
	}

}
