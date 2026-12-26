package com.gmail.llemaxiss.app.domain.userProfile.controller;

import com.gmail.llemaxiss.app._common.config.OpenApiConfig;
import com.gmail.llemaxiss.app._common.controller.CommonController;
import com.gmail.llemaxiss.app._common.model.response.ErrorResponse;
import com.gmail.llemaxiss.app._common.security.annotation.RequirePermission;
import com.gmail.llemaxiss.app.domain.permission.enums.Permission;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.domain.userProfile.mapper.UserProfileMapper;
import com.gmail.llemaxiss.app.domain.userProfile.model.request.UserProfileUpdateModel;
import com.gmail.llemaxiss.app.domain.userProfile.model.response.UserProfileModel;
import com.gmail.llemaxiss.app.domain.userProfile.service.UserProfileService;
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
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

import static com.gmail.llemaxiss.app._common.component.AppProperty.API_URL_PART;

@RequiredArgsConstructor
@RestController
@RequestMapping(UserProfileController.URL)
@Tag(
  name = "User profile",
  description = "User profile management"
)
@SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
public class UserProfileController extends CommonController {
  
  public static final String URL = API_URL_PART + "/user-profiles";
  
  private final UserProfileService userProfileService;
  
  @GetMapping("/{id}")
  @RequirePermission(Permission.READ_USER_PROFILE)
  @Operation(
    summary = "Get user profile by id",
    description = "Retrieves a specific profile by its id"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = UserProfileModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "User profile not found",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<UserProfileModel> getUserProfileById(
    @Parameter(
      name = "id",
      description = "User profile id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id
  ) {
    UserProfile userProfile = userProfileService.getUserProfileById(id);
    
    UserProfileModel userProfileModel = UserProfileMapper.toModelFromEntity(userProfile);
    
    return ResponseEntity.ok(userProfileModel);
  }
  
  @PutMapping("/{id}")
  @RequirePermission(Permission.UPDATE_USER_PROFILE)
  @Operation(
    summary = "Update an existing user profile",
    description = "Updates an existing user profile"
  )
  @ApiResponses(value = {
    @ApiResponse(
      responseCode = "200",
      description = "Successful operation",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = UserProfileModel.class)
      )
    ),
    @ApiResponse(
      responseCode = "400",
      description = "Validation failed or profile already exists",
      content = @Content(
        mediaType = MediaType.APPLICATION_JSON_VALUE,
        schema = @Schema(implementation = ErrorResponse.class)
      )
    )
  })
  public ResponseEntity<UserProfileModel> updateUserProfile(
    @Parameter(
      name = "id",
      description = "User profile id",
      required = true,
      example = "10000000-0000-0000-0000-000000000001"
    )
    @PathVariable(name = "id") @NotNull UUID id,
    @Valid @RequestBody UserProfileUpdateModel model
  ) {
    UserProfile userProfile = userProfileService.updateUserProfile(id, model);
    
    UserProfileModel userProfileModel = UserProfileMapper.toModelFromEntity(userProfile);
    
    return ResponseEntity.ok(userProfileModel);
  }
  
}
