package com.gmail.llemaxiss.app.permission.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import com.gmail.llemaxiss.app._common.enums.common.CommonStringEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@AllArgsConstructor
@ToString
@Getter
public enum Permission implements CommonStringEnum {
  
  // ROLE //
  CREATE_ROLE("CREATE_ROLE"),
  READ_ROLE("READ_ROLE"),
  UPDATE_ROLE("UPDATE_ROLE"),
  DELETE_ROLE("DELETE_ROLE"),
  
  // USER //
  CREATE_USER("CREATE_USER"),
  READ_USER("READ_USER"),
  UPDATE_USER("UPDATE_USER"),
  DELETE_USER("DELETE_USER"),
  ACTIVATE_USER("ACTIVATE_USER"),
  
  // USER_PROFILE //
  READ_USER_PROFILE("READ_USER_PROFILE"),
  UPDATE_USER_PROFILE("UPDATE_USER_PROFILE"),
  
  // USER_ROLE //
  CREATE_USER_ROLE("CREATE_USER_ROLE"),
  READ_USER_ROLE("READ_USER_ROLE"),
  DELETE_USER_ROLE("DELETE_USER_ROLE"),
  
  // STUDENT //
  CREATE_STUDENT("CREATE_STUDENT"),
  READ_STUDENT("READ_STUDENT"),
  DELETE_STUDENT("DELETE_STUDENT"),
  
  // PARENT //
  CREATE_PARENT("CREATE_PARENT"),
  READ_PARENT("READ_PARENT"),
  DELETE_PARENT("DELETE_PARENT"),
  
  // TEACHER //
  CREATE_TEACHER("CREATE_TEACHER"),
  READ_TEACHER("READ_TEACHER"),
  DELETE_TEACHER("DELETE_TEACHER");
  ;
  
  @JsonValue
  private final String id;
  
}
