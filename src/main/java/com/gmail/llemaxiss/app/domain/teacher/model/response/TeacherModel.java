package com.gmail.llemaxiss.app.domain.teacher.model.response;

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
@Schema(description = "Response model containing teacher information")
public class TeacherModel extends CommonEntityModel {
  
  @Schema(description = "User profile of the teacher")
  private UserProfileModel userProfile;
  
}
