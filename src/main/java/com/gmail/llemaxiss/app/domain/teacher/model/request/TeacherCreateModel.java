package com.gmail.llemaxiss.app.domain.teacher.model.request;

import com.gmail.llemaxiss.app.domain.userProfile.model.request.UserProfileCreateModel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@ToString
@Getter
@Setter
@Schema(description = "Request model for creating a new teacher")
public class TeacherCreateModel {
  
  @NotNull
  @Valid
  @Schema(
    description = "User profile of the teacher",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private UserProfileCreateModel userProfile;
  
}
