package com.gmail.llemaxiss.app.unit.teacher.manager;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.teacher.modelFactory.TeacherModelFactory;
import com.gmail.llemaxiss.app._common.userProfile.modelFactory.UserProfileModelFactory;
import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.teacher.entity.Teacher;
import com.gmail.llemaxiss.app.domain.teacher.model.request.TeacherCreateModel;
import com.gmail.llemaxiss.app.domain.teacher.service.TeacherService;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.manager.teacher.TeacherManagerImpl;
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
public class TeacherManagerImplTest extends CommonImplTest {
  
  @Mock
  private TeacherService teacherService;
  
  @Mock
  private UserProfileManager userProfileManager;
  
  @InjectMocks
  private TeacherManagerImpl teacherManager;
  
  //region Create
  @Nested
  class Create {
    
    @Test
    public void createSuccessfully() {
      TeacherCreateModel model = TeacherModelFactory.ivanCreateModel();
      
      UserProfile userProfile = UserProfileModelFactory.ivanEntity();
      
      Teacher teacher = TeacherModelFactory.entity(UUID.randomUUID(), userProfile);
      
      when(
        userProfileManager.createUserProfileWithRole(
          model.getUserProfile(), RoleType.TEACHER
        )
      )
        .thenReturn(userProfile);
      
      when(
        teacherService.createTeacher(
          userProfile, model
        )
      )
        .thenReturn(teacher);
      
      Teacher result = teacherManager.createTeacher(model);
      
      assertThat(result)
        .isSameAs(teacher);
      
      InOrder inOrder = inOrder(userProfileManager, teacherService);
      
      inOrder
        .verify(userProfileManager)
        .createUserProfileWithRole(
          model.getUserProfile(), RoleType.TEACHER
        );
      
      inOrder.verify(teacherService)
        .createTeacher(userProfile, model);
    }
    
    @Test
    public void createWhenUserProfileAlreadyExistsCommonException() {
      TeacherCreateModel model = TeacherModelFactory.ivanCreateModel();
      
      when(
        userProfileManager.createUserProfileWithRole(
          model.getUserProfile(), RoleType.TEACHER
        )
      )
        .thenThrow(
          new CommonException(
            ErrorCode.USER_PROFILE_ALREADY_EXISTS,
            "UserProfile already exists"
          )
        );
      
      assertThatThrownBy(() -> {
        teacherManager.createTeacher(model);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.USER_PROFILE_ALREADY_EXISTS
        );
      
      verify(
        teacherService,
        never()
      )
        .createTeacher(
          any(UserProfile.class),
          any(TeacherCreateModel.class)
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
      
      Teacher teacher = TeacherModelFactory.ivanEntity();
      teacher.setId(id);
      
      UserProfile userProfile = teacher.getUserProfile();
      
      when(
        teacherService.getTeacherById(id)
      )
        .thenReturn(teacher);
      
      teacherManager.deleteTeacher(id);
      
      InOrder inOrder = inOrder(teacherService, userProfileManager);
      
      inOrder.verify(teacherService)
        .getTeacherById(id);
      
      inOrder.verify(teacherService)
        .deleteTeacher(id);
      
      inOrder.verify(userProfileManager)
        .revokeRoleAndDeleteUnusedUserProfile(
          userProfile, RoleType.TEACHER
        );
    }
    
    @Test
    public void deleteWhenTeacherNotFoundCommonException() {
      UUID id = UUID.randomUUID();
      
      when(
        teacherService.getTeacherById(id)
      )
        .thenThrow(
          new CommonException(
            ErrorCode.TEACHER_NOT_FOUND,
            "Teacher not found"
          )
        );
      
      assertThatThrownBy(() -> {
        teacherManager.deleteTeacher(id);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.TEACHER_NOT_FOUND
        );
      
      verify(
        teacherService,
        never()
      )
        .deleteTeacher(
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