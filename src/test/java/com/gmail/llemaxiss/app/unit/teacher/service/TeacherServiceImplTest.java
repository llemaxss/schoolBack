package com.gmail.llemaxiss.app.unit.teacher.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.teacher.modelFactory.TeacherModelFactory;
import com.gmail.llemaxiss.app._common.userProfile.modelFactory.UserProfileModelFactory;
import com.gmail.llemaxiss.app.domain.teacher.entity.Teacher;
import com.gmail.llemaxiss.app.domain.teacher.model.request.TeacherCreateModel;
import com.gmail.llemaxiss.app.domain.teacher.repository.TeacherRepository;
import com.gmail.llemaxiss.app.domain.teacher.service.TeacherServiceImpl;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.unit._common.CommonServiceImplTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TeacherServiceImplTest extends CommonServiceImplTest {
  
  @Mock
  private TeacherRepository teacherRepository;
  
  @Spy
  @InjectMocks
  private TeacherServiceImpl teacherService;
  
  @BeforeEach
  public void setUp() throws Exception {
    setUpEntityManager(teacherService);
  }
  
  //region Create
  @Nested
  class Create {
    
    @Test
    public void createSuccessfully() {
      UserProfile userProfile = UserProfileModelFactory.ivanEntity();
      
      TeacherCreateModel model = TeacherModelFactory.ivanCreateModel();
      
      Teacher savedTeacher = TeacherModelFactory.entity(UUID.randomUUID(), userProfile);
      
      when(
        teacherRepository.save(
          any(Teacher.class)
        )
      )
        .thenReturn(savedTeacher);
      
      Teacher result = teacherService.createTeacher(userProfile, model);
      
      assertThat(result)
        .isNotNull();
      
      assertThat(
        result.getId()
      )
        .isEqualTo(savedTeacher.getId());
      
      assertThat(
        result.getUserProfile()
      )
        .isSameAs(userProfile);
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
      
      doReturn(teacher)
        .when(teacherService)
        .getTeacherById(id);
      
      teacherService.deleteTeacher(id);
      
      verify(
        teacherService
      )
        .getTeacherById(id);
      
      verify(
        teacherRepository
      )
        .delete(teacher);
    }
    
    @Test
    public void deleteWhenTeacherNotFoundCommonException() {
      UUID id = UUID.randomUUID();
      
      when(
        teacherRepository.findById(id)
      )
        .thenReturn(Optional.empty());
      
      assertThatThrownBy(() -> {
        teacherService.deleteTeacher(id);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.TEACHER_NOT_FOUND
        );
      
      verify(
        teacherRepository,
        never()
      )
        .delete(
          any(Teacher.class)
        );
    }
    
  }
  //endregion Delete
  
  //region Other
  @Nested
  class Other {
    
    @Test
    public void getByIdSuccessfully() {
      UUID id = UUID.randomUUID();
      
      Teacher teacher = TeacherModelFactory.ivanEntity();
      teacher.setId(id);
      
      when(
        teacherRepository.findById(id)
      )
        .thenReturn(
          Optional.of(teacher)
        );
      
      Teacher result = teacherService.getTeacherById(id);
      
      assertThat(result)
        .isNotNull();
      
      assertThat(
        result.getId()
      )
        .isEqualTo(id);
    }
    
    @Test
    public void teacherNotFoundCommonException() {
      when(
        teacherRepository.findById(
          any(UUID.class)
        )
      )
        .thenReturn(Optional.empty());
      
      assertThatThrownBy(() -> {
        teacherService.getTeacherById(
          UUID.randomUUID()
        );
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.TEACHER_NOT_FOUND
        );
    }
    
  }
  //endregion Other
  
}