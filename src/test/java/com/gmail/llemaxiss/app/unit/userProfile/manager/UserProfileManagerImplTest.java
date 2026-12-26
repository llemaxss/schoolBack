package com.gmail.llemaxiss.app.unit.userProfile.manager;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.userProfile.modelFactory.UserProfileModelFactory;
import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.user.entity.User;
import com.gmail.llemaxiss.app.domain.userContact.service.UserContactService;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.domain.userProfile.model.request.UserProfileCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.service.UserProfileService;
import com.gmail.llemaxiss.app.domain.userRole.service.UserRoleService;
import com.gmail.llemaxiss.app.manager.userProfile.UserProfileManagerImpl;
import com.gmail.llemaxiss.app.unit._common.CommonImplTest;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserProfileManagerImplTest extends CommonImplTest {
  
  private static final Set<RoleType> PROFILE_ROLE_TYPES = Set.of(
    RoleType.STUDENT,
    RoleType.PARENT,
    RoleType.TEACHER
  );
  
  @Mock
  private UserProfileService userProfileService;
  
  @Mock
  private UserRoleService userRoleService;
  
  @Mock
  private UserContactService userContactService;
  
  @InjectMocks
  private UserProfileManagerImpl userProfileManager;
  
  //region Create
  @Nested
  class Create {
    
    @Test
    public void createWithRoleSuccessfully() {
      UserProfileCreateModel model = UserProfileModelFactory.ivanCreateModel();
      
      UserProfile userProfile = UserProfileModelFactory.ivanEntity();
      
      when(
        userProfileService.createUserProfile(model)
      )
        .thenReturn(userProfile);
      
      UserProfile result = userProfileManager.createUserProfileWithRole(model, RoleType.STUDENT);
      
      assertThat(result)
        .isSameAs(userProfile);
      
      InOrder inOrder = inOrder(userProfileService, userRoleService);
      
      inOrder.verify(userProfileService)
        .createUserProfile(model);
      
      inOrder.verify(userRoleService)
        .assignRoleType(
          userProfile.getUser(),
          RoleType.STUDENT
        );
    }
    
    @Test
    public void createWhenUserProfileAlreadyExistsCommonException() {
      UserProfileCreateModel model = UserProfileModelFactory.ivanCreateModel();
      
      when(
        userProfileService.createUserProfile(model)
      )
        .thenThrow(
          new CommonException(ErrorCode.USER_PROFILE_ALREADY_EXISTS, "UserProfile already exists")
        );
      
      assertThatThrownBy(
        () -> userProfileManager.createUserProfileWithRole(model, RoleType.STUDENT)
      )
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.USER_PROFILE_ALREADY_EXISTS
        );
      
      verify(
        userRoleService,
        never()
      )
        .assignRoleType(
          any(User.class),
          any(RoleType.class)
        );
    }
    
  }
  //endregion Create
  
  //region Delete
  @Nested
  class Delete {
    
    @Test
    public void revokeRoleAndDeleteUnusedUserProfileSuccessfully() {
      UserProfile userProfile = UserProfileModelFactory.ivanEntity();
      UUID userProfileId = userProfile.getId();
      User user = userProfile.getUser();
      
      when(
        userRoleService.hasAnyRoleType(user, PROFILE_ROLE_TYPES)
      )
        .thenReturn(false);
      
      userProfileManager.revokeRoleAndDeleteUnusedUserProfile(userProfile, RoleType.STUDENT);
      
      InOrder inOrder = inOrder(userRoleService, userContactService, userProfileService);
      
      inOrder.verify(userRoleService)
        .revokeRoleType(user, RoleType.STUDENT);
      
      inOrder.verify(userContactService)
        .deleteUserContactsByUserProfileId(userProfileId);
      
      inOrder.verify(userProfileService)
        .deleteUserProfile(userProfileId);
    }
    
    @Test
    public void revokeRoleAndKeepUserProfileWhenUsedByAnotherRole() {
      UserProfile userProfile = UserProfileModelFactory.ivanEntity();
      User user = userProfile.getUser();
      
      when(
        userRoleService.hasAnyRoleType(user, PROFILE_ROLE_TYPES)
      )
        .thenReturn(true);
      
      userProfileManager.revokeRoleAndDeleteUnusedUserProfile(userProfile, RoleType.PARENT);
      
      verify(
        userRoleService
      )
        .revokeRoleType(user, RoleType.PARENT);
      
      verify(
        userContactService,
        never()
      )
        .deleteUserContactsByUserProfileId(
          any(UUID.class)
        );
      
      verify(
        userProfileService,
        never()
      )
        .deleteUserProfile(
          any(UUID.class)
        );
    }
    
  }
  //endregion Delete
  
}