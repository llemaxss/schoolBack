package com.gmail.llemaxiss.app.unit.parent.manager;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.parent.modelFactory.ParentModelFactory;
import com.gmail.llemaxiss.app._common.userProfile.modelFactory.UserProfileModelFactory;
import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentCreateModel;
import com.gmail.llemaxiss.app.domain.parent.service.ParentService;
import com.gmail.llemaxiss.app.domain.studentParent.service.StudentParentService;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.manager.parent.ParentManagerImpl;
import com.gmail.llemaxiss.app.manager.userProfile.UserProfileManager;
import com.gmail.llemaxiss.app.unit._common.CommonImplTest;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ParentManagerImplTest extends CommonImplTest {
  
  @Mock
  private ParentService parentService;
  
  @Mock
  private StudentParentService studentParentService;
  
  @Mock
  private UserProfileManager userProfileManager;
  
  @InjectMocks
  private ParentManagerImpl parentManager;
  
  //region Create
  @Nested
  class Create {
    
    @Test
    public void createSuccessfully() {
      ParentCreateModel model = ParentModelFactory.ivanCreateModel();
      
      UserProfile userProfile = UserProfileModelFactory.ivanEntity();
      
      Parent parent = ParentModelFactory.entity(UUID.randomUUID(), userProfile);
      
      when(
        userProfileManager.createUserProfileWithRole(
          model.getUserProfile(), RoleType.PARENT
        )
      )
        .thenReturn(userProfile);
      
      when(
        parentService.createParent(
          userProfile, model
        )
      )
        .thenReturn(parent);
      
      Parent result = parentManager.createParent(model);
      
      assertThat(result)
        .isSameAs(parent);
      
      InOrder inOrder = inOrder(userProfileManager, parentService);
      
      inOrder.verify(userProfileManager)
        .createUserProfileWithRole(
          model.getUserProfile(), RoleType.PARENT
        );
      
      inOrder.verify(parentService)
        .createParent(userProfile, model);
    }
    
    @Test
    public void createWhenUserProfileAlreadyExistsCommonException() {
      ParentCreateModel model = ParentModelFactory.ivanCreateModel();
      
      when(
        userProfileManager.createUserProfileWithRole(
          model.getUserProfile(), RoleType.PARENT
        )
      )
        .thenThrow(
          new CommonException(
            ErrorCode.USER_PROFILE_ALREADY_EXISTS,
            "UserProfile already exists"
          )
        );
      
      assertThatThrownBy(() -> {
        parentManager.createParent(model);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.USER_PROFILE_ALREADY_EXISTS
        );
      
      verify(
        parentService,
        never()
      )
        .createParent(
          any(UserProfile.class),
          any(ParentCreateModel.class)
        );
    }
    
  }
  //endregion Create
  
  //region Delete
  @Nested
  class Delete {
    
    @Test
    public void deleteSuccessfully() {
      UUID id = UUID.randomUUID();
      
      Parent parent = ParentModelFactory.ivanEntity();
      parent.setId(id);
      
      UserProfile userProfile = parent.getUserProfile();
      
      when(
        parentService.getParentById(id)
      )
        .thenReturn(parent);
      
      parentManager.deleteParent(id);
      
      InOrder inOrder = inOrder(parentService, studentParentService, userProfileManager);
      
      inOrder.verify(parentService)
        .getParentById(id);
      
      inOrder.verify(studentParentService)
        .deleteStudentParentsByParentId(id);
      
      inOrder.verify(parentService)
        .deleteParent(id);
      
      inOrder.verify(userProfileManager)
        .revokeRoleAndDeleteUnusedUserProfile(
          userProfile, RoleType.PARENT
        );
    }
    
    @Test
    public void deleteWhenParentNotFoundCommonException() {
      UUID id = UUID.randomUUID();
      
      when(
        parentService.getParentById(id)
      )
        .thenThrow(
          new CommonException(
            ErrorCode.PARENT_NOT_FOUND,
            "Parent not found"
          )
        );
      
      assertThatThrownBy(() -> {
        parentManager.deleteParent(id);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.PARENT_NOT_FOUND
        );
      
      verify(
        studentParentService,
        never()
      )
        .deleteStudentParentsByParentId(
          any(UUID.class)
        );
      
      verify(
        parentService,
        never()
      )
        .deleteParent(
          any(UUID.class)
        );
      
      verify(
        userProfileManager,
        never()
      )
        .revokeRoleAndDeleteUnusedUserProfile(
          any(UserProfile.class),
          any(RoleType.class)
        );
    }
    
  }
  //endregion Delete
  
}