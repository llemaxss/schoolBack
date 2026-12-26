package com.gmail.llemaxiss.app.manager.parent;

import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentCreateModel;
import com.gmail.llemaxiss.app.domain.parent.service.ParentService;
import com.gmail.llemaxiss.app.domain.studentParent.service.StudentParentService;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.manager.userProfile.UserProfileManager;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Component
public class ParentManagerImpl implements ParentManager {
  
  private final ParentService parentService;
  
  private final StudentParentService studentParentService;
  
  private final UserProfileManager userProfileManager;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public Parent createParent(@NotNull ParentCreateModel model) {
    UserProfile userProfile = userProfileManager.createUserProfileWithRole(
      model.getUserProfile(),
      RoleType.PARENT
    );
    
    return parentService.createParent(userProfile, model);
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteParent(@NotNull UUID id) {
    Parent parent = parentService.getParentById(id);
    
    UserProfile userProfile = parent.getUserProfile();
    
    studentParentService.deleteStudentParentsByParentId(id);
    
    parentService.deleteParent(id);
    
    userProfileManager.revokeRoleAndDeleteUnusedUserProfile(userProfile, RoleType.PARENT);
  }
  
}
