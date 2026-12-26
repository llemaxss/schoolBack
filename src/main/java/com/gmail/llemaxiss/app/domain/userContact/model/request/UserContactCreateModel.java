package com.gmail.llemaxiss.app.domain.userContact.model.request;

import com.gmail.llemaxiss.app.domain.userContact.enums.ContactType;
import com.gmail.llemaxiss.app.domain.userProfile.model.response.UserProfileIdModel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@ToString
@Getter
@Setter
@Schema(description = "Request model for creating a new user contact")
public class UserContactCreateModel {
  
  @NotNull
  @Schema(
    description = "User profile associated with this contact",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private UserProfileIdModel userProfile;
  
  @NotNull
  @Schema(
    description = "Contact type",
    example = "PHONE",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private ContactType type;
  
  @NotBlank
  @Schema(
    description = "Contact value: phone number or e-mail address",
    example = "+79001234567",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private String value;
  
  @Schema(
    description = "Is it the primary contact of this type for the user profile (false by default)",
    example = "false",
    requiredMode = Schema.RequiredMode.NOT_REQUIRED
  )
  private Boolean isPrimary = false;
  
  @Schema(description = "Comment to the contact", example = "Work phone")
  private String comment;
  
}