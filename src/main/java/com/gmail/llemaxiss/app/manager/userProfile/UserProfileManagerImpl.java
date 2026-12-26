package com.gmail.llemaxiss.app.manager.userProfile;

import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.user.entity.User;
import com.gmail.llemaxiss.app.domain.userContact.service.UserContactService;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.domain.userProfile.model.request.UserProfileCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.service.UserProfileService;
import com.gmail.llemaxiss.app.domain.userRole.service.UserRoleService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Slf4j
@RequiredArgsConstructor
@Component
public class UserProfileManagerImpl implements UserProfileManager {
  
  private static final Set<RoleType> PROFILE_ROLE_TYPES = Set.of(
    RoleType.STUDENT,
    RoleType.PARENT,
    RoleType.TEACHER
  );
  
  private final UserProfileService userProfileService;
  
  private final UserRoleService userRoleService;
  
  private final UserContactService userContactService;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public UserProfile createUserProfileWithRole(@NotNull UserProfileCreateModel model,
                                               @NotNull RoleType roleType) {
    UserProfile userProfile = userProfileService.createUserProfile(model);
    
    userRoleService.assignRoleType(userProfile.getUser(), roleType);
    
    return userProfile;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void revokeRoleAndDeleteUnusedUserProfile(@NotNull UserProfile userProfile,
                                                   @NotNull RoleType roleType) {
    User user = userProfile.getUser();
    
    userRoleService.revokeRoleType(user, roleType);
    
    boolean isUsed = userRoleService.hasAnyRoleType(user, PROFILE_ROLE_TYPES);
    
    if (isUsed) {
      log.info("UserProfile {} is still used by another role, skip deleting", userProfile.getId());
      return;
    }
    
    userContactService.deleteUserContactsByUserProfileId(userProfile.getId());
    
    userProfileService.deleteUserProfile(userProfile.getId());
  }
  
}