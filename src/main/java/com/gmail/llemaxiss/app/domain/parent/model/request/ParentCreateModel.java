package com.gmail.llemaxiss.app.domain.parent.model.request;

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
@Schema(description = "Request model for creating a new parent")
public class ParentCreateModel {
  
  @NotNull
  @Valid
  @Schema(
    description = "User profile of the parent",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private UserProfileCreateModel userProfile;
  
}
