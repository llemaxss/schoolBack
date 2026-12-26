package com.gmail.llemaxiss.app.domain.academicYear.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@NoArgsConstructor
@ToString
@Getter
@Setter
@Schema(description = "Request model for creating a new academic year")
public class AcademicYearCreateModel {
  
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
