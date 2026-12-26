package com.gmail.llemaxiss.app.domain.schoolClass.model.request;

import com.gmail.llemaxiss.app.domain.schoolClass.service.SchoolClassService;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@NoArgsConstructor
@ToString
@Getter
@Setter
@Schema(description = "Request model for updating an existing school class")
public class SchoolClassUpdateModel {
  
  @Schema(
    description = "School class id to update",
    example = "10000000-0000-0000-0000-000000000001",
    requiredMode = Schema.RequiredMode.NOT_REQUIRED
  )
  private UUID id;
  
  @NotNull
  @Schema(
    description = "Class number from " + SchoolClassService.MIN_NUMBER + " to " + SchoolClassService.MAX_NUMBER,
    example = "5",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private Integer number;
  
  @NotBlank
  @Schema(
    description = "Class letter, one character",
    example = "A",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private String letter;
  
}