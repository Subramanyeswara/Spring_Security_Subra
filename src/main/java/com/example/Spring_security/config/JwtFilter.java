/*
 * package com.example.Spring_security.config;
 * 
 * import java.io.IOException;
 * 
 * import org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.security.authentication.
 * UsernamePasswordAuthenticationToken; import
 * org.springframework.security.core.Authentication; import
 * org.springframework.security.core.context.SecurityContextHolder; import
 * org.springframework.security.core.userdetails.UserDetails; import
 * org.springframework.security.core.userdetails.UserDetailsService; import
 * org.springframework.security.web.authentication.
 * WebAuthenticationDetailsSource; import
 * org.springframework.stereotype.Component; import
 * org.springframework.web.filter.OncePerRequestFilter; import
 * java.util.function.Function; import
 * com.example.Spring_security.service.JwtService;
 * 
 * import io.jsonwebtoken.Claims; import io.jsonwebtoken.Jwts; import
 * jakarta.servlet.FilterChain; import jakarta.servlet.ServletException; import
 * jakarta.servlet.http.HttpServletRequest; import
 * jakarta.servlet.http.HttpServletResponse;
 * 
 * @Component public class JwtFilter extends OncePerRequestFilter {
 * 
 * @Autowired private JwtService jwtService;
 * 
 * @Autowired private UserDetailsService userDetailsService;
 * 
 * @Override protected void doFilterInternal(HttpServletRequest request,
 * HttpServletResponse response, FilterChain filterChain) throws
 * ServletException, IOException { // TODO Auto-generated method stub
 * 
 * final String authHeader = request.getHeader("Authorization");
 * 
 * if (authHeader == null || !authHeader.startsWith("Bearer ")) {
 * filterChain.doFilter(request, response); return; }
 * 
 * try { final String jwt = authHeader.substring(7); final String userEmail =
 * jwtService.extractUsername(jwt);
 * 
 * Authentication authentication =
 * SecurityContextHolder.getContext().getAuthentication();
 * 
 * if (userEmail != null && authentication == null) { UserDetails userDetails =
 * this.userDetailsService.loadUserByUsername(userEmail);
 * 
 * if (jwtService.isTokenValid(jwt, userDetails)) {
 * UsernamePasswordAuthenticationToken authToken = new
 * UsernamePasswordAuthenticationToken(userDetails, null,
 * userDetails.getAuthorities());
 * 
 * authToken.setDetails(new
 * WebAuthenticationDetailsSource().buildDetails(request));
 * SecurityContextHolder.getContext().setAuthentication(authToken); } }
 * 
 * filterChain.doFilter(request, response); } catch (Exception exception) {
 * System.out.println("Exception in JwtFilter: " + exception.getMessage());
 * throw exception; }
 * 
 * }
 * 
 * // Validate token public boolean isTokenValid(String token, UserDetails
 * userDetails) { final String username = extractUsername(token); return
 * (username.equals(userDetails.getUsername())) && !isTokenExpired(token); }
 * 
 * public String extractUsername(String token) { return extractClaim(token,
 * Claims::getSubject); }
 * 
 * private boolean isTokenExpired(String token) { return
 * extractExpiration(token).before(new Date()); }
 * 
 * private Date extractExpiration(String token) { return extractClaim(token,
 * Claims::getExpiration); }
 * 
 * public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
 * final Claims claims = extractAllClaims(token); return
 * claimsResolver.apply(claims); }
 * 
 * private Claims extractAllClaims(String token) { return
 * Jwts.parserBuilder().setSigningKey(getSignInKey()).build().parseClaimsJws(
 * token).getBody(); }
 * 
 * }
 */

//package com.example.SBT5_Spring_Security.config;
package com.example.Spring_security.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.Spring_security.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	private JwtService jwtService;
	@Autowired
	private UserDetailsService userDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub

		final String authHeader = request.getHeader("Authorization");

		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}

		try {
			final String jwt = authHeader.substring(7);
			final String userEmail = jwtService.extractUsername(jwt);

			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

			if (userEmail != null && authentication == null) {
				UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

				if (jwtService.isTokenValid(jwt, userDetails)) {
					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,
							null, userDetails.getAuthorities());

					authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(authToken);
				}
			}

			filterChain.doFilter(request, response);
		} catch (Exception exception) {
			System.out.println("Exception in JwtFilter: " + exception.getMessage());
			throw exception;
		}

	}

}
