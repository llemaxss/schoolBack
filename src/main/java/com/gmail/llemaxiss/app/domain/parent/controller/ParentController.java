package com.gmail.llemaxiss.app.domain.parent.controller;

import com.gmail.llemaxiss.app._common.config.OpenApiConfig;
import com.gmail.llemaxiss.app._common.controller.CommonController;
import com.gmail.llemaxiss.app._common.model.response.ErrorResponse;
import com.gmail.llemaxiss.app._common.security.annotation.RequirePermission;
import com.gmail.llemaxiss.app.domain.parent.service.ParentService;
import com.gmail.llemaxiss.app.domain.permission.enums.Permission;
import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.mapper.ParentMapper;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentCreateModel;
import com.gmail.llemaxiss.app.domain.parent.model.response.ParentModel;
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
@RequestMapping(ParentController.URL)
@Tag(
  name = "Parent",
  description = "Parent management"
)
@SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
public class ParentController extends CommonController {
  
  public static final String URL = API_URL_PART + "/parents";
  
  private final ParentService parentService;
  
  private final StudentParentManager studentParentManager;
  
  @PostMapping
  @RequirePermission(Permission.CREATE_PARENT)
  @Operation(
    summary = "Create a new parent",
    description = "Creates a new parent together with a new user profile and assigns the parent role to the user"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "201",
      description = "Parent created successfully",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ParentModel.class)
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
  public ResponseEntity<ParentModel> createParent(@Valid @RequestBody ParentCreateModel model) {
    Parent parent = parentService.createParent(model);
    
    ParentModel parentModel = ParentMapper.toModelFromEntity(parent);
    
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(parentModel);
  }
  
  @GetMapping("/{id}")
  @RequirePermission(Permission.READ_PARENT)
  @Operation(
    summary = "Get parent by id",
    description = "Retrieves a specific parent by its id"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ParentModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Parent not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<ParentModel> getParentById(
    @Parameter(
      name = "id",
      description = "Parent id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    Parent parent = parentService.getParentById(id);
    
    ParentModel parentModel = ParentMapper.toModelFromEntity(parent);
    
    return ResponseEntity.ok(parentModel);
  }
  
  @DeleteMapping("/{id}")
  @RequirePermission(Permission.DELETE_PARENT)
  @Operation(
    summary = "Delete a parent by id",
    description = "Soft deletes a parent, revokes the parent role from the user "
      + "and soft deletes the user profile, if it is not used by another role"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "204",
      description = "Parent deleted successfully"
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Parent not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<Void> deleteParent(
    @Parameter(
      name = "id",
      description = "Parent id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    studentParentManager.deleteParent(id);
    
    return ResponseEntity.noContent()
      .build();
  }
  
}
