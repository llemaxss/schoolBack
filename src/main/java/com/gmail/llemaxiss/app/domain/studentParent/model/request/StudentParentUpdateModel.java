package com.gmail.llemaxiss.app.domain.studentParent.model.request;

import com.gmail.llemaxiss.app.domain.studentParent.enums.RelationType;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "Request model for updating an existing links between student and parent")
public class StudentParentUpdateModel {
  
  @Schema(
    description = "Link id to update",
    example = "10000000-0000-0000-0000-000000000001",
    requiredMode = Schema.RequiredMode.NOT_REQUIRED
  )
  private UUID id;
  
  @NotNull
  @Schema(
    description = "Relation type between the parent and the student",
    example = "MOTHER",
    requiredMode = Schema.RequiredMode.REQUIRED
  )
  private RelationType relationType;
  
}
