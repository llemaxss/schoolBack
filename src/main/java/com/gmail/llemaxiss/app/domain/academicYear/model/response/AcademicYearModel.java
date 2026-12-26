package com.gmail.llemaxiss.app.domain.academicYear.model.response;

import com.gmail.llemaxiss.app._common.model.response.CommonEntityModel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@NoArgsConstructor
@ToString(callSuper = true)
@Getter
@Setter
@Schema(description = "Response model containing academic year information")
public class AcademicYearModel extends CommonEntityModel {
  
  @Schema(description = "Academic year name", example = "2026/2027")
  private String name;
  
  @Schema(description = "First day of the academic year", example = "2026-09-01")
  private LocalDate dateStart;
  
  @Schema(description = "Last day of the academic year", example = "2027-05-31")
  private LocalDate dateEnd;
  
}
