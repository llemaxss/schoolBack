package com.gmail.llemaxiss.app.manager.userProfile;

import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.domain.userProfile.model.request.UserProfileCreateModel;
import jakarta.validation.constraints.NotNull;

public interface UserProfileManager {
  
  /**
   * Creates a new {@link UserProfile} and assigns the role type to its user
   *
   * @param model    the creation request model of the user profile
   * @param roleType the role type to be assigned to the user
   *
   * @return the created {@link UserProfile}
   */
  @NotNull
  UserProfile createUserProfileWithRole(@NotNull UserProfileCreateModel model,
                                        @NotNull RoleType roleType);
  
  /**
   * Revokes the role type from the user of the profile. If the user has no more student,
   * parent or teacher roles, deletes the profile together with its contacts
   *
   * @param userProfile the user profile
   * @param roleType    the role type to be revoked
   */
  void revokeRoleAndDeleteUnusedUserProfile(@NotNull UserProfile userProfile,
                                            @NotNull RoleType roleType);
  
}
