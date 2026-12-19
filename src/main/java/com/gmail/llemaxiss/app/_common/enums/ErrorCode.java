package com.gmail.llemaxiss.app._common.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import com.gmail.llemaxiss.app._common.enums.common.CommonStringEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

/**
 * Enumeration of business error codes used across the application
 *
 * <p>
 * Each code has a unique string identifier that can be used by the frontend
 * to display localized error messages.
 * </p>
 */
@AllArgsConstructor
@ToString
@Getter
public enum ErrorCode implements CommonStringEnum {
  
  // COMMON //
  INTERNAL_ERROR("INTERNAL_ERROR"),
  VALIDATION_FAILED("VALIDATION_FAILED"),
  AUTHENTICATED_USER_NOT_FOUND("AUTHENTICATED_USER_NOT_FOUND"),
  AUTHENTICATION_FAILED("AUTHENTICATION_FAILED"),
  ACCESS_DENIED("ACCESS_DENIED"),
  BAD_REQUEST("BAD_REQUEST"),
  NOT_FOUND("NOT_FOUND"),
  METHOD_NOT_ALLOWED("METHOD_NOT_ALLOWED"),
  UNSUPPORTED_MEDIA_TYPE("UNSUPPORTED_MEDIA_TYPE"),
  INVALID_ENUM_VALUE("INVALID_ENUM_VALUE"),
  
  // ROLE //
  ROLE_NOT_FOUND("ROLE_NOT_FOUND"),
  ROLE_NAME_ALREADY_EXISTS("ROLE_NAME_ALREADY_EXISTS"),
  
  // USER //
  USER_NOT_FOUND("USER_NOT_FOUND"),
  USER_USERNAME_ALREADY_EXISTS("USER_USERNAME_ALREADY_EXISTS"),
  USER_PROTECTED("USER_PROTECTED"),
  USER_SELF_ACTION_FORBIDDEN("USER_SELF_ACTION_FORBIDDEN"),
  
  // USER_PROFILE //
  USER_PROFILE_NOT_FOUND("USER_PROFILE_NOT_FOUND"),
  USER_PROFILE_ALREADY_EXISTS("USER_PROFILE_ALREADY_EXISTS"),
  
  // USER_CONTACT //
  USER_CONTACT_NOT_FOUND("USER_CONTACT_NOT_FOUND"),
  USER_CONTACT_ALREADY_EXISTS("USER_CONTACT_ALREADY_EXISTS"),
  USER_CONTACT_VALUE_INVALID("USER_CONTACT_VALUE_INVALID"),
  
  // STUDENT //
  STUDENT_NOT_FOUND("STUDENT_NOT_FOUND"),
  
  // PARENT //
  PARENT_NOT_FOUND("PARENT_NOT_FOUND"),
  
  // TEACHER //
  TEACHER_NOT_FOUND("TEACHER_NOT_FOUND"),
  ;
  
  @JsonValue
  private final String id;
  
}
