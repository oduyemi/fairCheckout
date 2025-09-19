package com.paysure.middlewarecheckout.api.auth.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.Serial;
import java.io.Serializable;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtTokenUtil implements Serializable {

	@Serial
	private static final long serialVersionUID = -2550185165626007488L;
	
	public static final long JWT_TOKEN_VALIDITY = 5 * 60 * 60; //60 mins


	@Value("${jwt.secret}")
	private String SECRET_KEY;




	private SecretKey getSignInKey512() {
		byte[] decodedKey = Base64.getDecoder().decode(SECRET_KEY);
		return new SecretKeySpec(decodedKey, 0, decodedKey.length, "HmacSHA512");
	}


	public String getAudienceFromToken(String token) {
		return getClaimFromToken(token, Claims::getAudience);
	}

	public String getSubjectFromToken(String token) {
		return getClaimFromToken(token, Claims::getSubject);
	}
	public String getUsernameFromToken(String token) {
		return getClaimFromToken(token, Claims::getId);
	}

	public Date getIssuedAtDateFromToken(String token) {
		return getClaimFromToken(token, Claims::getIssuedAt);
	}

	public Date getExpirationDateFromToken(String token) {
		return getClaimFromToken(token, Claims::getExpiration);
	}

	public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
		final Claims claims = getAllClaimsFromToken(token);
		return claimsResolver.apply(claims);
	}

	private Claims getAllClaimsFromToken(String token) {
		try {
			return Jwts.parserBuilder()
					.setSigningKey(getSignInKey512())
					.build()
					.parseClaimsJws(token)
					.getBody();
		} catch (JwtException e) {
			// Handle invalid token
			throw new SecurityException("Invalid JWT token", e);
		}
	}

	private Boolean isTokenExpired(String token) {
		final Date expiration = getExpirationDateFromToken(token);
		return expiration.before(new Date());
	}

	private Boolean ignoreTokenExpiration(String token) {
		// here you specify tokens, for that the expiration is ignored
		return false;
	}

	public String generateToken(UserDetails userDetails) {
		Map<String, Object> claims = new HashMap<>();
		return doGenerateToken(claims, userDetails.getUsername());
	}


	public String generateTokenAlt(UserDetails userDetails, Map<String, Object> claims) {
		return doGenerateToken(claims, userDetails.getUsername());
	}

	private String doGenerateToken(Map<String, Object> claims, String userDetails) {

		return Jwts.builder()
				.setClaims(claims)
				.setId(userDetails)
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY*1000))
				.signWith(getSignInKey512(), SignatureAlgorithm.HS512)
				.compact();
	}

	public Boolean canTokenBeRefreshed(String token) {
		return (!isTokenExpired(token) || ignoreTokenExpiration(token));
	}

	public Boolean validateToken(String token, UserDetails userDetails) {
		final String username = getUsernameFromToken(token);
		try {
			Jwts.parserBuilder()
					.setSigningKey(getSignInKey512())
					.build()
					.parseClaimsJws(token);
			return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
		} catch (JwtException ex) {
			// Handle invalid signature
			return false;
		}
	}
}
