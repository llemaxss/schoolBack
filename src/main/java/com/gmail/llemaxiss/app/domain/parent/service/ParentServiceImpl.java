package com.gmail.llemaxiss.app.domain.parent.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.service.CommonService;
import com.gmail.llemaxiss.app.domain.parent.repository.ParentRepository;
import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentCreateModel;
import com.gmail.llemaxiss.app.domain.user.entity.User;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.domain.userProfile.service.UserProfileService;
import com.gmail.llemaxiss.app.domain.userRole.service.UserRoleService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class ParentServiceImpl extends CommonService implements ParentService {

  private final ParentRepository parentRepository;
  
  private final UserProfileService userProfileService;
  
  private final UserRoleService userRoleService;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Parent getParentById(@NotNull UUID id) {
    Optional<Parent> parentOptional = parentRepository.findById(id);
    
    if (parentOptional.isEmpty()) {
      String message = String.format("Parent by id %s not found", id);
      
      throw new CommonException(ErrorCode.PARENT_NOT_FOUND, message);
    }
    
    return parentOptional.get();
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public Parent createParent(@NotNull ParentCreateModel model) {
    UserProfile userProfile = userProfileService.createUserProfile(model.getUserProfile());
    
    Parent parent = new Parent();
    parent.setUserProfile(userProfile);
    
    parent = parentRepository.save(parent);
    
    userRoleService.assignRoleType(userProfile.getUser(), RoleType.PARENT);
    
    log.info("Parent created successfully with id: {}", parent.getId());
    
    return parent;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteParent(@NotNull UUID id) {
    log.info("Deleting Parent with id: {}", id);
    
    Parent parent = getParentById(id);
    
    UserProfile userProfile = parent.getUserProfile();
    User user = userProfile.getUser();
    
    parentRepository.delete(parent);
    
    userRoleService.revokeRoleType(user, RoleType.PARENT);
    
    userProfileService.deleteUserProfileIfUnused(userProfile);
    
    log.info("Parent deleted successfully with id: {}", id);
  }
  
}
