package com.gmail.llemaxiss.app.domain.student.controller;

import com.gmail.llemaxiss.app._common.config.OpenApiConfig;
import com.gmail.llemaxiss.app._common.controller.CommonController;
import com.gmail.llemaxiss.app._common.model.response.ErrorResponse;
import com.gmail.llemaxiss.app._common.security.annotation.RequirePermission;
import com.gmail.llemaxiss.app.domain.permission.enums.Permission;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.mapper.StudentMapper;
import com.gmail.llemaxiss.app.domain.student.model.request.StudentCreateModel;
import com.gmail.llemaxiss.app.domain.student.model.response.StudentModel;
import com.gmail.llemaxiss.app.domain.student.service.StudentService;
import com.gmail.llemaxiss.app.domain.studentParent.manager.StudentParentManager;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

import static com.gmail.llemaxiss.app._common.component.AppProperty.API_URL_PART;

@RequiredArgsConstructor
@RestController
@RequestMapping(StudentController.URL)
@Tag(
  name = "Student",
  description = "Student management"
)
@SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
public class StudentController extends CommonController {
  
  public static final String URL = API_URL_PART + "/students";
  
  private final StudentService studentService;
  
  private final StudentParentManager studentParentManager;
  
  @PostMapping
  @RequirePermission(Permission.CREATE_STUDENT)
  @Operation(
    summary = "Create a new student",
    description = "Creates a new student together with a new user profile and assigns the student role to the user"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "201",
      description = "Student created successfully",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = StudentModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Validation failed or user profile already exists",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<StudentModel> createStudent(@Valid @RequestBody StudentCreateModel model) {
    Student student = studentService.createStudent(model);
    
    StudentModel studentModel = StudentMapper.toModelFromEntity(student);
    
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(studentModel);
  }
  
  @GetMapping("/{id}")
  @RequirePermission(Permission.READ_STUDENT)
  @Operation(
    summary = "Get student by id",
    description = "Retrieves a specific student by its id"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = StudentModel.class)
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
  public ResponseEntity<StudentModel> getStudentById(
    @Parameter(
      name = "id",
      description = "Student id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    Student student = studentService.getStudentById(id);
    
    StudentModel studentModel = StudentMapper.toModelFromEntity(student);
    
    return ResponseEntity.ok(studentModel);
  }
  
  @DeleteMapping("/{id}")
  @RequirePermission(Permission.DELETE_STUDENT)
  @Operation(
    summary = "Delete a student by id",
    description = "Soft deletes a student, revokes the student role from the user "
      + "and soft deletes the user profile, if it is not used by another role"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "204",
      description = "Student deleted successfully"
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
  public ResponseEntity<Void> deleteStudent(
    @Parameter(
      name = "id",
      description = "Student id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    studentParentManager.deleteStudent(id);
    
    return ResponseEntity.noContent()
      .build();
  }
  
}