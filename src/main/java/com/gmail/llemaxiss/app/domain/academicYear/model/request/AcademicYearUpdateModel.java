package com.gmail.llemaxiss.app.domain.academicYear.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.UUID;

@NoArgsConstructor
@ToString
@Getter
@Setter
@Schema(description = "Request model for updating an existing academic year")
public class AcademicYearUpdateModel {
  
  @Schema(
    description = "Academic year id to update",
    example = "10000000-0000-0000-0000-000000000001",
    requiredMode = Schema.RequiredMode.NOT_REQUIRED
  )
  private UUID id;
  
  @NotBlank
  @Schema(
    description = "Academic year name",
    example = "2026/2027",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private String name;
  
  @NotNull
  @Schema(
    description = "First day of the academic year",
    example = "2026-09-01",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private LocalDate dateStart;
  
  @NotNull
  @Schema(
    description = "Last day of the academic year",
    example = "2027-05-31",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private LocalDate dateEnd;
  
}
