package com.gmail.llemaxiss.app.domain.academicYear.controller;

import com.gmail.llemaxiss.app._common.config.OpenApiConfig;
import com.gmail.llemaxiss.app._common.controller.CommonController;
import com.gmail.llemaxiss.app._common.model.response.ErrorResponse;
import com.gmail.llemaxiss.app._common.security.annotation.RequirePermission;
import com.gmail.llemaxiss.app.domain.academicYear.entity.AcademicYear;
import com.gmail.llemaxiss.app.domain.academicYear.mapper.AcademicYearMapper;
import com.gmail.llemaxiss.app.domain.academicYear.model.request.AcademicYearCreateModel;
import com.gmail.llemaxiss.app.domain.academicYear.model.request.AcademicYearUpdateModel;
import com.gmail.llemaxiss.app.domain.academicYear.model.response.AcademicYearModel;
import com.gmail.llemaxiss.app.domain.academicYear.service.AcademicYearService;
import com.gmail.llemaxiss.app.domain.permission.enums.Permission;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

import static com.gmail.llemaxiss.app._common.component.AppProperty.API_URL_PART;

@RequiredArgsConstructor
@RestController
@RequestMapping(AcademicYearController.URL)
@Tag(
  name = "Academic year",
  description = "Academic year management"
)
@SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
public class AcademicYearController extends CommonController {
  
  public static final String URL = API_URL_PART + "/academic-years";
  
  private final AcademicYearService academicYearService;
  
  @PostMapping
  @RequirePermission(Permission.CREATE_ACADEMIC_YEAR)
  @Operation(
    summary = "Create a new academic year",
    description = "Creates an academic year"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "201",
      description = "Academic year created successfully",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = AcademicYearModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Validation failed, name already exists or period overlaps",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<AcademicYearModel> createAcademicYear(
    @Valid @RequestBody AcademicYearCreateModel model
  ) {
    AcademicYear academicYear = academicYearService.createAcademicYear(model);
    
    AcademicYearModel academicYearModel = AcademicYearMapper.toModelFromEntity(academicYear);
    
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(academicYearModel);
  }
  
  @GetMapping("/{id}")
  @RequirePermission(Permission.READ_ACADEMIC_YEAR)
  @Operation(
    summary = "Get academic year by id",
    description = "Retrieves a specific academic year by its id"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = AcademicYearModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Academic year not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<AcademicYearModel> getAcademicYearById(
    @Parameter(
      name = "id",
      description = "Academic year id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    AcademicYear academicYear = academicYearService.getAcademicYearById(id);
    
    AcademicYearModel academicYearModel = AcademicYearMapper.toModelFromEntity(academicYear);
    
    return ResponseEntity.ok(academicYearModel);
  }
  
  @GetMapping
  @RequirePermission(Permission.READ_ACADEMIC_YEAR)
  @Operation(
    summary = "Get all academic years",
    description = "Retrieves all academic years ordered by the start date"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        array = @ArraySchema(
          schema = @Schema(implementation = AcademicYearModel.class)
        )
      )
    )
  })
  public ResponseEntity<List<AcademicYearModel>> getAcademicYears() {
    List<AcademicYear> academicYears = academicYearService.getAcademicYears();
    
    List<AcademicYearModel> academicYearModels = academicYears.stream()
      .map(AcademicYearMapper::toModelFromEntity)
      .toList();
    
    return ResponseEntity.ok(academicYearModels);
  }
  
  @GetMapping("/current")
  @RequirePermission(Permission.READ_ACADEMIC_YEAR)
  @Operation(
    summary = "Get the current academic year",
    description = "Retrieves the academic year that includes today"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = AcademicYearModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "There is no academic year for today",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<AcademicYearModel> getCurrentAcademicYear() {
    AcademicYear academicYear = academicYearService.getCurrentAcademicYear();
    
    AcademicYearModel academicYearModel = AcademicYearMapper.toModelFromEntity(academicYear);
    
    return ResponseEntity.ok(academicYearModel);
  }
  
  @PutMapping("/{id}")
  @RequirePermission(Permission.UPDATE_ACADEMIC_YEAR)
  @Operation(
    summary = "Update an academic year",
    description = "Updates the name and the period of an existing academic year"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = AcademicYearModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Validation failed, academic year not found, name already exists or period overlaps",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<AcademicYearModel> updateAcademicYear(
    @Parameter(
      name = "id",
      description = "Academic year id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id,
    @Valid @RequestBody AcademicYearUpdateModel model
  ) {
    AcademicYear academicYear = academicYearService.updateAcademicYear(id, model);
    
    AcademicYearModel academicYearModel = AcademicYearMapper.toModelFromEntity(academicYear);
    
    return ResponseEntity.ok(academicYearModel);
  }
  
  @DeleteMapping("/{id}")
  @RequirePermission(Permission.DELETE_ACADEMIC_YEAR)
  @Operation(
    summary = "Delete an academic year by id",
    description = "Soft deletes an academic year"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "204",
      description = "Academic year deleted successfully"
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Academic year not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<Void> deleteAcademicYear(
    @Parameter(
      name = "id",
      description = "Academic year id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    academicYearService.deleteAcademicYear(id);
    
    return ResponseEntity.noContent()
      .build();
  }
  
}