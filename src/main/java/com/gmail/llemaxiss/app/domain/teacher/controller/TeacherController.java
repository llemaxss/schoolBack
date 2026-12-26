package com.gmail.llemaxiss.app.domain.teacher.controller;

import com.gmail.llemaxiss.app._common.config.OpenApiConfig;
import com.gmail.llemaxiss.app._common.controller.CommonController;
import com.gmail.llemaxiss.app._common.model.response.ErrorResponse;
import com.gmail.llemaxiss.app._common.security.annotation.RequirePermission;
import com.gmail.llemaxiss.app.domain.permission.enums.Permission;
import com.gmail.llemaxiss.app.domain.teacher.entity.Teacher;
import com.gmail.llemaxiss.app.domain.teacher.mapper.TeacherMapper;
import com.gmail.llemaxiss.app.domain.teacher.model.request.TeacherCreateModel;
import com.gmail.llemaxiss.app.domain.teacher.model.response.TeacherModel;
import com.gmail.llemaxiss.app.domain.teacher.service.TeacherService;
import com.gmail.llemaxiss.app.manager.teacher.TeacherManager;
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
@RequestMapping(TeacherController.URL)
@Tag(
  name = "Teacher",
  description = "Teacher management"
)
@SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
public class TeacherController extends CommonController {
  
  public static final String URL = API_URL_PART + "/teachers";
  
  private final TeacherService teacherService;
  
  private final TeacherManager teacherManager;
  
  @PostMapping
  @RequirePermission(Permission.CREATE_TEACHER)
  @Operation(
    summary = "Create a new teacher",
    description = "Creates a new teacher together with a new user profile and assigns the teacher role to the user"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "201",
      description = "Teacher created successfully",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = TeacherModel.class)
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
  public ResponseEntity<TeacherModel> createTeacher(@Valid @RequestBody TeacherCreateModel model) {
    Teacher teacher = teacherManager.createTeacher(model);
    
    TeacherModel teacherModel = TeacherMapper.toModelFromEntity(teacher);
    
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(teacherModel);
  }
  
  @GetMapping("/{id}")
  @RequirePermission(Permission.READ_TEACHER)
  @Operation(
    summary = "Get teacher by id",
    description = "Retrieves a specific teacher by its id"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = TeacherModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Teacher not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<TeacherModel> getTeacherById(
    @Parameter(
      name = "id",
      description = "Teacher id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    Teacher teacher = teacherService.getTeacherById(id);
    
    TeacherModel teacherModel = TeacherMapper.toModelFromEntity(teacher);
    
    return ResponseEntity.ok(teacherModel);
  }
  
  @DeleteMapping("/{id}")
  @RequirePermission(Permission.DELETE_TEACHER)
  @Operation(
    summary = "Delete a teacher by id",
    description = "Soft deletes a teacher, revokes the teacher role from the user "
      + "and soft deletes the user profile, if it is not used by another role"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "204",
      description = "Teacher deleted successfully"
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Teacher not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<Void> deleteTeacher(
    @Parameter(
      name = "id",
      description = "Teacher id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    teacherManager.deleteTeacher(id);
    
    return ResponseEntity.noContent()
      .build();
  }
}
