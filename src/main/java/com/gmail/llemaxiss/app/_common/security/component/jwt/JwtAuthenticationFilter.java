package com.gmail.llemaxiss.app._common.security.component.jwt;

import com.gmail.llemaxiss.app._common.security.config.SecurityConfig;
import com.gmail.llemaxiss.app._common.security.util.SecurityUtil;
import com.gmail.llemaxiss.app.domain.appInfo.controller.AppInfoController;
import com.gmail.llemaxiss.app.domain.auth.controller.AuthController;
import com.gmail.llemaxiss.app.domain.user.service.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

  @Autowired
  private JwtHelper jwtHelper;

  @Autowired
  private UserService userService;

  @Override
  protected void doFilterInternal(HttpServletRequest request,
                                  HttpServletResponse response,
                                  FilterChain filterChain) throws ServletException, IOException {
    String path = request.getRequestURI();
    
    log.debug("Processing request for path: '{}'", path);
    
    if (
      path.startsWith(AuthController.URL)
        || path.startsWith(AppInfoController.URL)
        || path.startsWith(SecurityConfig.SWAGGER_UI)
        || path.startsWith(SecurityConfig.SWAGGER_V3_API_DOCS)
        || path.equals(SecurityConfig.ACTUATOR_HEALTH_URL)
    ) {
      log.debug("Skipping auth for path: '{}'", path);
      filterChain.doFilter(request, response);
      return;
    }
    
    String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
    log.debug("Authorization header: '{}'", authHeader);
    
    String username = null;
    String jwt = null;
    
    String bearerPrefix = SecurityUtil.BEARER_PREFIX;
    
    if (
      authHeader != null
        && authHeader.startsWith(bearerPrefix)
    ) {
      jwt = authHeader.substring(bearerPrefix.length());
      
      if (jwtHelper.validateJwtToken(jwt)) {
        username = jwtHelper.getUsernameFromJwtToken(jwt);
        
        log.debug("Extracted username from token: '{}'", username);
      } else {
        log.debug("JWT token is not valid");
      }
    }
    
    if (
      username != null
        && SecurityContextHolder.getContext()
        .getAuthentication() == null
    ) {
      log.info("Authenticating user: '{}'", username);
      
      try {
        UserDetails userDetails = userService.loadUserByUsername(username);
        
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
          userDetails,
          null,
          userDetails.getAuthorities()
        );
        
        authToken.setDetails(
          new WebAuthenticationDetailsSource()
            .buildDetails(request)
        );
        
        SecurityContextHolder.getContext()
          .setAuthentication(authToken);
        
        log.debug("User '{}' authenticated and set in SecurityContext", username);
      } catch (UsernameNotFoundException e) {
        log.debug("User '{}' from JWT token not found or inactive", username);
      }
    }
    
    filterChain.doFilter(request, response);
  }
}
