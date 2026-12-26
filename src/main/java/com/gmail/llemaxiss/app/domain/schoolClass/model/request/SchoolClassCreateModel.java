package com.gmail.llemaxiss.app.domain.schoolClass.model.request;

import com.gmail.llemaxiss.app.domain.academicYear.model.response.AcademicYearIdModel;
import com.gmail.llemaxiss.app.domain.schoolClass.service.SchoolClassService;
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
@Schema(description = "Request model for creating a new school class")
public class SchoolClassCreateModel {
  
  @NotNull
  @Schema(
    description = "Academic year of the school class",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private AcademicYearIdModel academicYear;
  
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