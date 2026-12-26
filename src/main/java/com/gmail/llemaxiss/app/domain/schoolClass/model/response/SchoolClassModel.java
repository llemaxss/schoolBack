package com.gmail.llemaxiss.app.domain.schoolClass.model.response;

import com.gmail.llemaxiss.app._common.model.response.CommonEntityModel;
import com.gmail.llemaxiss.app.domain.academicYear.model.response.AcademicYearIdModel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@ToString(callSuper = true)
@Getter
@Setter
@Schema(description = "Response model containing school class information")
public class SchoolClassModel extends CommonEntityModel {
  
  @Schema(description = "Academic year of the school class")
  private AcademicYearIdModel academicYear;
  
  @Schema(description = "Class number", example = "5")
  private Integer number;
  
  @Schema(description = "Class letter", example = "A")
  private String letter;
  
}