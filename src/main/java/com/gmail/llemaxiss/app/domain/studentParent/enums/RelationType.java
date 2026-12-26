package com.gmail.llemaxiss.app.domain.studentParent.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import com.gmail.llemaxiss.app._common.enums.common.CommonStringEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@AllArgsConstructor
@ToString
@Getter
public enum RelationType implements CommonStringEnum {
  
  MOTHER("MOTHER"),
  FATHER("FATHER"),
  GUARDIAN("GUARDIAN"),
  OTHER("OTHER"),
  ;
  
  @JsonValue
  private final String id;
  
}
