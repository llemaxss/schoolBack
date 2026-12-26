package com.gmail.llemaxiss.app.domain.schoolClass.controller;

import com.gmail.llemaxiss.app._common.config.OpenApiConfig;
import com.gmail.llemaxiss.app._common.controller.CommonController;
import com.gmail.llemaxiss.app._common.mapper.PageMapper;
import com.gmail.llemaxiss.app._common.model.request.PageRequestModel;
import com.gmail.llemaxiss.app._common.model.response.ErrorResponse;
import com.gmail.llemaxiss.app._common.model.response.PageModel;
import com.gmail.llemaxiss.app._common.security.annotation.RequirePermission;
import com.gmail.llemaxiss.app.domain.permission.enums.Permission;
import com.gmail.llemaxiss.app.domain.schoolClass.entity.SchoolClass;
import com.gmail.llemaxiss.app.domain.schoolClass.mapper.SchoolClassMapper;
import com.gmail.llemaxiss.app.domain.schoolClass.model.request.SchoolClassCreateModel;
import com.gmail.llemaxiss.app.domain.schoolClass.model.request.SchoolClassUpdateModel;
import com.gmail.llemaxiss.app.domain.schoolClass.model.response.SchoolClassModel;
import com.gmail.llemaxiss.app.domain.schoolClass.service.SchoolClassService;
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
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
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

import java.util.UUID;

import static com.gmail.llemaxiss.app._common.component.AppProperty.API_URL_PART;

@RequiredArgsConstructor
@RestController
@RequestMapping(SchoolClassController.URL)
@Tag(
  name = "School class",
  description = "School class management"
)
@SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
public class SchoolClassController extends CommonController {
  
  public static final String URL = API_URL_PART + "/school-classes";
  
  private final SchoolClassService schoolClassService;
  
  @PostMapping
  @RequirePermission(Permission.CREATE_SCHOOL_CLASS)
  @Operation(
    summary = "Create a new school class",
    description = "Creates a school class in the academic year"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "201",
      description = "School class created successfully",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = SchoolClassModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Validation failed, academic year not found or school class already exists",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<SchoolClassModel> createSchoolClass(
    @Valid @RequestBody SchoolClassCreateModel model
  ) {
    SchoolClass schoolClass = schoolClassService.createSchoolClass(model);
    
    SchoolClassModel schoolClassModel = SchoolClassMapper.toModelFromEntity(schoolClass);
    
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(schoolClassModel);
  }
  
  @GetMapping("/{id}")
  @RequirePermission(Permission.READ_SCHOOL_CLASS)
  @Operation(
    summary = "Get school class by id",
    description = "Retrieves a specific school class by its id"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = SchoolClassModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "School class not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<SchoolClassModel> getSchoolClassById(
    @Parameter(
      name = "id",
      description = "School class id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    SchoolClass schoolClass = schoolClassService.getSchoolClassById(id);
    
    SchoolClassModel schoolClassModel = SchoolClassMapper.toModelFromEntity(schoolClass);
    
    return ResponseEntity.ok(schoolClassModel);
  }
  
  @GetMapping
  @RequirePermission(Permission.READ_SCHOOL_CLASS)
  @Operation(
    summary = "Get school classes of the academic year",
    description = "Retrieves a page of school classes of the academic year"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation"
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Academic year not found or invalid page parameters",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<PageModel<SchoolClassModel>> getSchoolClasses(
    @Parameter(
      name = "academicYearId",
      description = "Academic year id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @RequestParam(name = "academicYearId") @NotNull UUID academicYearId,
    @ParameterObject PageRequestModel pageRequest
  ) {
    Page<SchoolClass> schoolClasses = schoolClassService.getSchoolClasses(academicYearId, pageRequest);
    
    PageModel<SchoolClassModel> pageModel = PageMapper.toModelFromPage(
      schoolClasses,
      SchoolClassMapper::toModelFromEntity
    );
    
    return ResponseEntity.ok(pageModel);
  }
  
  @PutMapping("/{id}")
  @RequirePermission(Permission.UPDATE_SCHOOL_CLASS)
  @Operation(
    summary = "Update a school class",
    description = "Updates an existing school class"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = SchoolClassModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Validation failed, school class not found or already exists",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<SchoolClassModel> updateSchoolClass(
    @Parameter(
      name = "id",
      description = "School class id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id,
    @Valid @RequestBody SchoolClassUpdateModel model
  ) {
    SchoolClass schoolClass = schoolClassService.updateSchoolClass(id, model);
    
    SchoolClassModel schoolClassModel = SchoolClassMapper.toModelFromEntity(schoolClass);
    
    return ResponseEntity.ok(schoolClassModel);
  }
  
  @DeleteMapping("/{id}")
  @RequirePermission(Permission.DELETE_SCHOOL_CLASS)
  @Operation(
    summary = "Delete a school class by id",
    description = "Soft deletes a school class"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "204",
      description = "School class deleted successfully"
    ),
    @ApiResponse(
      responseCode = "400",
      description = "School class not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<Void> deleteSchoolClass(
    @Parameter(
      name = "id",
      description = "School class id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    schoolClassService.deleteSchoolClass(id);
    
    return ResponseEntity.noContent()
      .build();
  }
  
}