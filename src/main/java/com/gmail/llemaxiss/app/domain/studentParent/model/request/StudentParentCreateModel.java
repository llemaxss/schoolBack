package com.gmail.llemaxiss.app.domain.studentParent.model.request;

import com.gmail.llemaxiss.app.domain.parent.model.response.ParentIdModel;
import com.gmail.llemaxiss.app.domain.student.model.response.StudentIdModel;
import com.gmail.llemaxiss.app.domain.studentParent.enums.RelationType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@ToString
@Getter
@Setter
@Schema(description = "Request model for creating a new links between student and parent")
public class StudentParentCreateModel {
  
  @NotNull
  @Schema(
    description = "Student to be linked to the parent",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private StudentIdModel student;
  
  @NotNull
  @Schema(
    description = "Parent to be linked to the student",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private ParentIdModel parent;
  
  @NotNull
  @Schema(
    description = "Relation type between the parent and the student",
    example = "MOTHER",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private RelationType relationType;
  
}
