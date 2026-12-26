package com.gmail.llemaxiss.app.domain.role.model.request;

import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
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
@Schema(description = "Request model for creating a new role")
public class RoleCreateModel {
  
  @NotBlank
  @Schema(
    description = "Unique name of the role",
    example = "Administrator",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private String name;
  
  @NotNull
  @Schema(
    description = "Type of the role",
    example = "ADMIN",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private RoleType type;
  
}
