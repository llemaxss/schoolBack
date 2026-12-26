package com.gmail.llemaxiss.app.domain.studentParent.controller;

import com.gmail.llemaxiss.app._common.config.OpenApiConfig;
import com.gmail.llemaxiss.app._common.controller.CommonController;
import com.gmail.llemaxiss.app._common.model.response.ErrorResponse;
import com.gmail.llemaxiss.app._common.security.annotation.RequirePermission;
import com.gmail.llemaxiss.app.domain.permission.enums.Permission;
import com.gmail.llemaxiss.app.domain.studentParent.entity.StudentParent;
import com.gmail.llemaxiss.app.domain.studentParent.mapper.StudentParentMapper;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentCreateModel;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentUpdateModel;
import com.gmail.llemaxiss.app.domain.studentParent.model.response.StudentParentModel;
import com.gmail.llemaxiss.app.domain.studentParent.service.StudentParentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

import static com.gmail.llemaxiss.app._common.component.AppProperty.API_URL_PART;

@RequiredArgsConstructor
@RestController
@RequestMapping(StudentParentController.URL)
@Tag(
  name = "Student parent",
  description = "Links between students and their parents"
)
@SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
public class StudentParentController extends CommonController {
  
  public static final String URL = API_URL_PART + "/student-parents";
  
  private final StudentParentService studentParentService;
  
  @PostMapping
  @RequirePermission(Permission.CREATE_STUDENT_PARENT)
  @Operation(
    summary = "Link a parent to a student",
    description = "Creates a link between an existing student and an existing parent with a relation type"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "201",
      description = "Link created successfully",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = StudentParentModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Validation failed, student or parent not found or link already exists",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<StudentParentModel> createStudentParent(
    @Valid @RequestBody StudentParentCreateModel model
  ) {
    StudentParent studentParent = studentParentService.createStudentParent(model);
    
    StudentParentModel studentParentModel = StudentParentMapper.toModelFromEntity(studentParent);
    
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(studentParentModel);
  }
  
  @GetMapping("/{id}")
  @RequirePermission(Permission.READ_STUDENT_PARENT)
  @Operation(
    summary = "Get student parent link by id",
    description = "Retrieves a specific link between a student and a parent by its id"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = StudentParentModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Link not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<StudentParentModel> getStudentParentById(
    @Parameter(
      name = "id",
      description = "Student parent link id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    StudentParent studentParent = studentParentService.getStudentParentById(id);
    
    StudentParentModel studentParentModel = StudentParentMapper.toModelFromEntity(studentParent);
    
    return ResponseEntity.ok(studentParentModel);
  }
  
  @GetMapping
  @RequirePermission(Permission.READ_STUDENT_PARENT)
  @Operation(
    summary = "Get student parent links by student id",
    description = "Retrieves all links between the student and his parents"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        array = @ArraySchema(
          schema = @Schema(implementation = StudentParentModel.class)
        )
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Student not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<List<StudentParentModel>> getStudentParentsByStudentId(
    @Parameter(
      name = "studentId",
      description = "Student id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @RequestParam(name = "studentId") @NotNull UUID studentId
  ) {
    List<StudentParent> studentParents = studentParentService.getStudentParentsByStudentId(studentId);
    
    List<StudentParentModel> studentParentModels = studentParents.stream()
      .map(StudentParentMapper::toModelFromEntity)
      .toList();
    
    return ResponseEntity.ok(studentParentModels);
  }
  
  @PutMapping("/{id}")
  @RequirePermission(Permission.UPDATE_STUDENT_PARENT)
  @Operation(
    summary = "Update a student parent link",
    description = "Updates the relation type of an existing link between a student and a parent"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = StudentParentModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Validation failed or link not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<StudentParentModel> updateStudentParent(
    @Parameter(
      name = "id",
      description = "Student parent link id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id,
    @Valid @RequestBody StudentParentUpdateModel model
  ) {
    StudentParent studentParent = studentParentService.updateStudentParent(id, model);
    
    StudentParentModel studentParentModel = StudentParentMapper.toModelFromEntity(studentParent);
    
    return ResponseEntity.ok(studentParentModel);
  }
  
  @DeleteMapping("/{id}")
  @RequirePermission(Permission.DELETE_STUDENT_PARENT)
  @Operation(
    summary = "Delete a student parent link by id",
    description = "Soft deletes a link between a student and a parent"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "204",
      description = "Link deleted successfully"
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Link not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<Void> deleteStudentParent(
    @Parameter(
      name = "id",
      description = "Student parent link id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    studentParentService.deleteStudentParent(id);
    
    return ResponseEntity.noContent()
      .build();
  }
  
}