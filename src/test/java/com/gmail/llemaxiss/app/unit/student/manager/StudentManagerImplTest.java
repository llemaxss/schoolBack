package com.gmail.llemaxiss.app.unit.student.manager;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.student.modelFactory.StudentModelFactory;
import com.gmail.llemaxiss.app._common.userProfile.modelFactory.UserProfileModelFactory;
import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.model.request.StudentCreateModel;
import com.gmail.llemaxiss.app.domain.student.service.StudentService;
import com.gmail.llemaxiss.app.domain.studentParent.service.StudentParentService;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.manager.student.StudentManagerImpl;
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
public class StudentManagerImplTest extends CommonImplTest {
  
  @Mock
  private StudentService studentService;
  
  @Mock
  private StudentParentService studentParentService;
  
  @Mock
  private UserProfileManager userProfileManager;
  
  @InjectMocks
  private StudentManagerImpl studentManager;
  
  //region Create
  @Nested
  class Create {
    
    @Test
    public void createSuccessfully() {
      StudentCreateModel model = StudentModelFactory.ivanCreateModel();
      
      UserProfile userProfile = UserProfileModelFactory.ivanEntity();
      
      Student student = StudentModelFactory.entity(UUID.randomUUID(), userProfile);
      
      when(
        userProfileManager.createUserProfileWithRole(
          model.getUserProfile(), RoleType.STUDENT
        )
      )
        .thenReturn(userProfile);
      
      when(
        studentService.createStudent(
          userProfile, model
        )
      )
        .thenReturn(student);
      
      Student result = studentManager.createStudent(model);
      
      assertThat(result)
        .isSameAs(student);
      
      InOrder inOrder = inOrder(userProfileManager, studentService);
      
      inOrder
        .verify(userProfileManager)
        .createUserProfileWithRole(
          model.getUserProfile(), RoleType.STUDENT
        );
      
      inOrder.verify(studentService)
        .createStudent(userProfile, model);
    }
    
    @Test
    public void createWhenUserProfileAlreadyExistsCommonException() {
      StudentCreateModel model = StudentModelFactory.ivanCreateModel();
      
      when(
        userProfileManager.createUserProfileWithRole(
          model.getUserProfile(), RoleType.STUDENT
        )
      )
        .thenThrow(
          new CommonException(
            ErrorCode.USER_PROFILE_ALREADY_EXISTS,
            "UserProfile already exists"
          )
        );
      
      assertThatThrownBy(() -> {
        studentManager.createStudent(model);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.USER_PROFILE_ALREADY_EXISTS
        );
      
      verify(
        studentService,
        never()
      )
        .createStudent(
          any(UserProfile.class),
          any(StudentCreateModel.class)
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
      
      Student student = StudentModelFactory.ivanEntity();
      student.setId(id);
      
      UserProfile userProfile = student.getUserProfile();
      
      when(
        studentService.getStudentById(id)
      )
        .thenReturn(student);
      
      studentManager.deleteStudent(id);
      
      InOrder inOrder = inOrder(studentService, studentParentService, userProfileManager);
      
      inOrder.verify(studentService)
        .getStudentById(id);
      
      inOrder.verify(studentParentService)
        .deleteStudentParentsByStudentId(id);
      
      inOrder.verify(studentService)
        .deleteStudent(id);
      
      inOrder.verify(userProfileManager)
        .revokeRoleAndDeleteUnusedUserProfile(
          userProfile, RoleType.STUDENT
        );
    }
    
    @Test
    public void deleteWhenStudentNotFoundCommonException() {
      UUID id = UUID.randomUUID();
      
      when(
        studentService.getStudentById(id)
      )
        .thenThrow(
          new CommonException(ErrorCode.STUDENT_NOT_FOUND, "Student not found")
        );
      
      assertThatThrownBy(() -> {
        studentManager.deleteStudent(id);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.STUDENT_NOT_FOUND
        );
      
      verify(
        studentParentService,
        never()
      )
        .deleteStudentParentsByStudentId(
          any(UUID.class)
        );
      
      verify(
        studentService,
        never()
      )
        .deleteStudent(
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