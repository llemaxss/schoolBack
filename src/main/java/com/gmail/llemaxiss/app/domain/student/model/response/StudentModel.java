package com.gmail.llemaxiss.app.domain.student.model.response;

import com.gmail.llemaxiss.app._common.model.response.CommonEntityModel;
import com.gmail.llemaxiss.app.domain.userProfile.model.response.UserProfileModel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@ToString(callSuper = true)
@Getter
@Setter
@Schema(description = "Response model containing student information")
public class StudentModel extends CommonEntityModel {
  
  @Schema(description = "User profile of the student")
  private UserProfileModel userProfile;
  
}
