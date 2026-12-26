package com.gmail.llemaxiss.app._common.component;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Common component of application properties
 */
@Getter
@Component
public class AppProperty {
  
  public static final int API_VERSION = 1;
  
  public static final String API_URL_PART = "/api/v" + API_VERSION;

  public static final String TABLE_PREFIX = "school_";
  
  public static final String SPRING_ROLE_PREFIX = "ROLE_";
  
  public static final int DEFAULT_PAGE_SIZE = 20;
  
  public static final int MAX_PAGE_SIZE = 100;

  @Value("${app.jwt-secret}")
  private String jwtSecret;

  @Value("${app.jwt-expiration-millis}")
  private long jwtExpirationMs;
  
  @Value("${app.version}")
  private String appVersion;
}
