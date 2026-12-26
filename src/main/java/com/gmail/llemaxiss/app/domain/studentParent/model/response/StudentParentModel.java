package com.gmail.llemaxiss.app.domain.studentParent.model.response;

import com.gmail.llemaxiss.app._common.model.response.CommonEntityModel;
import com.gmail.llemaxiss.app.domain.parent.model.response.ParentIdModel;
import com.gmail.llemaxiss.app.domain.student.model.response.StudentIdModel;
import com.gmail.llemaxiss.app.domain.studentParent.enums.RelationType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@ToString(callSuper = true)
@Getter
@Setter
@Schema(description = "Response model containing student parent information")
public class StudentParentModel extends CommonEntityModel {
  
  @Schema(description = "Student of the link")
  private StudentIdModel student;
  
  @Schema(description = "Parent of the link")
  private ParentIdModel parent;
  
  @Schema(description = "Relation type between the parent and the student", example = "MOTHER")
  private RelationType relationType;
  
}
