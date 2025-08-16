package com.login360.util;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.login360.dto.JwtTokenInfo;
import com.login360.model.AppUsers;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class JwtServiceUtil {
	public static final String AUTHORIZATION = "Authorization";

	@Value("${security.jwt.secret-key}")
	private String secretKey;

	@Value("${security.jwt.expiration-time}")
	private long jwtExpiration;

	public String extractUsername(String token) {
		return extractClaim(token, Claims::getSubject);
	}

	public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
		final Claims claims = extractAllClaims(token);
		return claimsResolver.apply(claims);
	}

	public String generateToken(AppUsers appUsers, UserDetails userDetails) {
		Map<String, Object> claims = new HashMap<>();
		claims.put("id", appUsers.getId());
		claims.put("userName", appUsers.getUsername());
		claims.put("email", appUsers.getEmail());
		claims.put("uid", appUsers.getUid());
		claims.put("deptCode", appUsers.getDepartment().getCode());
		claims.put("desigCode", appUsers.getDesignation().getCode());
		claims.put("employeeId", appUsers.getUid());
		claims.put("reportingId", appUsers.getReportingId());
		claims.put("roleCode", appUsers.getRole().getCode());
		claims.put("roleName", appUsers.getRole().getName());
		return generateToken(claims, userDetails);
	}

	public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
		return buildToken(extraClaims, userDetails, jwtExpiration);
	}

	public long getExpirationTime() {
		return jwtExpiration;
	}

	private String buildToken(Map<String, Object> extraClaims, UserDetails userDetails, long expiration) {
		return Jwts.builder().setClaims(extraClaims).setSubject(userDetails.getUsername())
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + expiration))
				.signWith(getSignInKey(), SignatureAlgorithm.HS256).compact();
	}

	public boolean isTokenValid(String token, UserDetails userDetails) {
		final String username = extractUsername(token);
		return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
	}

	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}

	private Date extractExpiration(String token) {
		return extractClaim(token, Claims::getExpiration);
	}

	private Claims extractAllClaims(String token) {
		return Jwts.parserBuilder().setSigningKey(getSignInKey()).build().parseClaimsJws(token).getBody();
	}

	private Key getSignInKey() {
		byte[] keyBytes = Decoders.BASE64.decode(secretKey);
		return Keys.hmacShaKeyFor(keyBytes);
	}

	public JwtTokenInfo getTokenInfo(HttpServletRequest request) {
		try {
			JwtTokenInfo jwtTokenInfo = new JwtTokenInfo();
			String authHeader = request.getHeader(AUTHORIZATION);
			if (authHeader != null) {
				final String jwt = authHeader.substring(7);
				Claims cliams = Jwts.parserBuilder().setSigningKey(getSignInKey()).build().parseClaimsJws(jwt)
						.getBody();
				jwtTokenInfo.setEmail(cliams.get("email").toString());
				jwtTokenInfo.setUid(cliams.get("uid").toString());
				jwtTokenInfo.setDeptCode(cliams.get("deptCode").toString());
				jwtTokenInfo.setDesigCode(cliams.get("desigCode").toString());
				jwtTokenInfo.setUserName(cliams.get("userName").toString());
				jwtTokenInfo.setRoleName(cliams.get("roleName").toString());
				jwtTokenInfo.setRoleCode(cliams.get("roleCode").toString());
				return jwtTokenInfo;
			}
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		return null;
	}

}
