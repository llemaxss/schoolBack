package com.gmail.llemaxiss.app.unit.student.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.student.modelFactory.StudentModelFactory;
import com.gmail.llemaxiss.app._common.userProfile.modelFactory.UserProfileModelFactory;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.model.request.StudentCreateModel;
import com.gmail.llemaxiss.app.domain.student.repository.StudentRepository;
import com.gmail.llemaxiss.app.domain.student.service.StudentServiceImpl;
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
public class StudentServiceImplTest extends CommonServiceImplTest {
  
  @Mock
  private StudentRepository studentRepository;
  
  @Spy
  @InjectMocks
  private StudentServiceImpl studentService;
  
  @BeforeEach
  public void setUp() throws Exception {
    setUpEntityManager(studentService);
  }
  
  //region Create
  @Nested
  class Create {
    
    @Test
    public void createSuccessfully() {
      UserProfile userProfile = UserProfileModelFactory.ivanEntity();
      
      StudentCreateModel model = StudentModelFactory.ivanCreateModel();
      
      Student savedStudent = StudentModelFactory.entity(UUID.randomUUID(), userProfile);
      
      when(
        studentRepository.save(
          any(Student.class)
        )
      )
        .thenReturn(savedStudent);
      
      Student result = studentService.createStudent(userProfile, model);
      
      assertThat(result)
        .isNotNull();
      
      assertThat(
        result.getId()
      )
        .isEqualTo(savedStudent.getId());
      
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
      
      Student student = StudentModelFactory.ivanEntity();
      student.setId(id);
      
      doReturn(student)
        .when(studentService)
        .getStudentById(id);
      
      studentService.deleteStudent(id);
      
      verify(
        studentService
      )
        .getStudentById(id);
      
      verify(
        studentRepository
      )
        .delete(student);
    }
    
    @Test
    public void deleteWhenStudentNotFoundCommonException() {
      UUID id = UUID.randomUUID();
      
      when(
        studentRepository.findById(id)
      )
        .thenReturn(Optional.empty());
      
      assertThatThrownBy(() -> {
        studentService.deleteStudent(id);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.STUDENT_NOT_FOUND
        );
      
      verify(
        studentRepository,
        never()
      )
        .delete(
          any(Student.class)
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
      
      Student student = StudentModelFactory.ivanEntity();
      student.setId(id);
      
      when(
        studentRepository.findById(id)
      )
        .thenReturn(
          Optional.of(student)
        );
      
      Student result = studentService.getStudentById(id);
      
      assertThat(result)
        .isNotNull();
      
      assertThat(
        result.getId()
      )
        .isEqualTo(id);
    }
    
    @Test
    public void studentNotFoundCommonException() {
      when(
        studentRepository.findById(
          any(UUID.class)
        )
      )
        .thenReturn(Optional.empty());
      
      assertThatThrownBy(() -> {
        studentService.getStudentById(
          UUID.randomUUID()
        );
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.STUDENT_NOT_FOUND
        );
    }
    
  }
  //endregion Other
  
}