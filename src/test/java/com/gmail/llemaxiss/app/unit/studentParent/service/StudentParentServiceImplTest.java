package com.gmail.llemaxiss.app.unit.studentParent.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.parent.modelFactory.ParentModelFactory;
import com.gmail.llemaxiss.app._common.student.modelFactory.StudentModelFactory;
import com.gmail.llemaxiss.app._common.studentParent.modelFactory.StudentParentModelFactory;
import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.service.ParentService;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.service.StudentService;
import com.gmail.llemaxiss.app.domain.studentParent.entity.StudentParent;
import com.gmail.llemaxiss.app.domain.studentParent.enums.RelationType;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentCreateModel;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentUpdateModel;
import com.gmail.llemaxiss.app.domain.studentParent.repository.StudentParentRepository;
import com.gmail.llemaxiss.app.domain.studentParent.service.StudentParentServiceImpl;
import com.gmail.llemaxiss.app.unit._common.CommonServiceImplTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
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
public class StudentParentServiceImplTest extends CommonServiceImplTest {
  
  @Mock
  private StudentParentRepository studentParentRepository;
  
  @Mock
  private StudentService studentService;
  
  @Mock
  private ParentService parentService;
  
  @Spy
  @InjectMocks
  private StudentParentServiceImpl studentParentService;
  
  @BeforeEach
  public void setUp() throws Exception {
    setUpEntityManager(studentParentService);
  }
  
  //region Create
  @Nested
  class Create {
    
    @Test
    public void createSuccessfully() {
      UUID studentId = UUID.randomUUID();
      UUID parentId = UUID.randomUUID();
      
      Student student = StudentModelFactory.ivanEntity();
      student.setId(studentId);
      
      Parent parent = ParentModelFactory.ivanEntity();
      parent.setId(parentId);
      
      StudentParentCreateModel model = StudentParentModelFactory.motherCreateModel(studentId, parentId);
      
      StudentParent savedStudentParent = StudentParentModelFactory.entity(
        UUID.randomUUID(),
        student,
        parent,
        RelationType.MOTHER
      );
      
      when(
        studentService.getStudentById(studentId)
      )
        .thenReturn(student);
      
      when(
        parentService.getParentById(parentId)
      )
        .thenReturn(parent);
      
      when(
        studentParentRepository.existsByStudentIdAndParentId(studentId, parentId)
      )
        .thenReturn(false);
      
      when(
        studentParentRepository.save(
          any(StudentParent.class)
        )
      )
        .thenReturn(savedStudentParent);
      
      StudentParent result = studentParentService.createStudentParent(model);
      
      assertThat(result)
        .isNotNull();
      
      assertThat(
        result.getId()
      )
        .isEqualTo(savedStudentParent.getId());
      
      assertThat(
        result.getStudent()
      )
        .isSameAs(student);
      
      assertThat(
        result.getParent()
      )
        .isSameAs(parent);
      
      assertThat(
        result.getRelationType()
      )
        .isEqualTo(RelationType.MOTHER);
    }
    
    @Test
    public void createWhenStudentNotFoundCommonException() {
      UUID studentId = UUID.randomUUID();
      UUID parentId = UUID.randomUUID();
      
      StudentParentCreateModel model = StudentParentModelFactory.motherCreateModel(studentId, parentId);
      
      when(
        studentService.getStudentById(studentId)
      )
        .thenThrow(
          new CommonException(
            ErrorCode.STUDENT_NOT_FOUND,
            "Student not found"
          )
        );
      
      assertThatThrownBy(() -> {
        studentParentService.createStudentParent(model);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.STUDENT_NOT_FOUND
        );
      
      verify(
        studentParentRepository,
        never()
      )
        .save(
          any(StudentParent.class)
        );
    }
    
    @Test
    public void createWhenParentNotFoundCommonException() {
      UUID studentId = UUID.randomUUID();
      UUID parentId = UUID.randomUUID();
      
      Student student = StudentModelFactory.ivanEntity();
      student.setId(studentId);
      
      StudentParentCreateModel model = StudentParentModelFactory.motherCreateModel(studentId, parentId);
      
      when(
        studentService.getStudentById(studentId)
      )
        .thenReturn(student);
      
      when(
        parentService.getParentById(parentId)
      )
        .thenThrow(
          new CommonException(
            ErrorCode.PARENT_NOT_FOUND,
            "Parent not found"
          )
        );
      
      assertThatThrownBy(() -> {
        studentParentService.createStudentParent(model);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.PARENT_NOT_FOUND
        );
      
      verify(
        studentParentRepository,
        never()
      )
        .save(
          any(StudentParent.class)
        );
    }
    
    @Test
    public void createWhenAlreadyExistsCommonException() {
      UUID studentId = UUID.randomUUID();
      UUID parentId = UUID.randomUUID();
      
      Student student = StudentModelFactory.ivanEntity();
      student.setId(studentId);
      
      Parent parent = ParentModelFactory.ivanEntity();
      parent.setId(parentId);
      
      StudentParentCreateModel model = StudentParentModelFactory.motherCreateModel(studentId, parentId);
      
      when(
        studentService.getStudentById(studentId)
      )
        .thenReturn(student);
      
      when(
        parentService.getParentById(parentId)
      )
        .thenReturn(parent);
      
      when(
        studentParentRepository.existsByStudentIdAndParentId(studentId, parentId)
      )
        .thenReturn(true);
      
      assertThatThrownBy(() -> {
        studentParentService.createStudentParent(model);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.STUDENT_PARENT_ALREADY_EXISTS
        );
      
      verify(
        studentParentRepository,
        never()
      )
        .save(
          any(StudentParent.class)
        );
    }
    
  }
  //endregion Create
  
  //region Update
  @Nested
  class Update {
    
    @Test
    public void updateSuccessfully() {
      UUID id = UUID.randomUUID();
      
      StudentParent studentParent = StudentParentModelFactory.entity(
        id,
        StudentModelFactory.ivanEntity(),
        ParentModelFactory.ivanEntity(),
        RelationType.MOTHER
      );
      
      StudentParentUpdateModel model = StudentParentModelFactory.fatherUpdateModel();
      
      doReturn(studentParent)
        .when(studentParentService)
        .getStudentParentById(id);
      
      when(
        studentParentRepository.save(studentParent)
      )
        .thenReturn(studentParent);
      
      StudentParent result = studentParentService.updateStudentParent(id, model);
      
      assertThat(
        result.getId()
      )
        .isEqualTo(id);
      
      assertThat(
        result.getRelationType()
      )
        .isEqualTo(RelationType.FATHER);
    }
    
    @Test
    public void updateWhenNotFoundCommonException() {
      UUID id = UUID.randomUUID();
      
      StudentParentUpdateModel model = StudentParentModelFactory.fatherUpdateModel();
      
      when(
        studentParentRepository.findById(id)
      )
        .thenReturn(Optional.empty());
      
      assertThatThrownBy(() -> {
        studentParentService.updateStudentParent(id, model);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.STUDENT_PARENT_NOT_FOUND
        );
      
      verify(
        studentParentRepository,
        never()
      )
        .save(
          any(StudentParent.class)
        );
    }
    
  }
  //endregion Update
  
  //region Delete
  @Nested
  class Delete {
    
    @Test
    public void deleteSuccessfully() {
      UUID id = UUID.randomUUID();
      
      StudentParent studentParent = StudentParentModelFactory.entity(
        id,
        StudentModelFactory.ivanEntity(),
        ParentModelFactory.ivanEntity(),
        RelationType.MOTHER
      );
      
      doReturn(studentParent)
        .when(studentParentService)
        .getStudentParentById(id);
      
      studentParentService.deleteStudentParent(id);
      
      verify(
        studentParentRepository
      )
        .delete(studentParent);
    }
    
    @Test
    public void deleteWhenNotFoundCommonException() {
      UUID id = UUID.randomUUID();
      
      when(
        studentParentRepository.findById(id)
      )
        .thenReturn(Optional.empty());
      
      assertThatThrownBy(() -> {
        studentParentService.deleteStudentParent(id);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.STUDENT_PARENT_NOT_FOUND
        );
      
      verify(
        studentParentRepository,
        never()
      )
        .delete(
          any(StudentParent.class)
        );
    }
    
    @Test
    public void deleteByStudentIdSuccessfully() {
      UUID studentId = UUID.randomUUID();
      
      StudentParent firstStudentParent = StudentParentModelFactory.entity(
        UUID.randomUUID(),
        StudentModelFactory.ivanEntity(),
        ParentModelFactory.ivanEntity(),
        RelationType.MOTHER
      );
      
      StudentParent secondStudentParent = StudentParentModelFactory.entity(
        UUID.randomUUID(),
        StudentModelFactory.ivanEntity(),
        ParentModelFactory.ivanEntity(),
        RelationType.FATHER
      );
      
      when(
        studentParentRepository.findAllByStudentId(studentId)
      )
        .thenReturn(
          List.of(firstStudentParent, secondStudentParent)
        );
      
      studentParentService.deleteStudentParentsByStudentId(studentId);
      
      verify(
        studentParentRepository
      )
        .delete(firstStudentParent);
      
      verify(
        studentParentRepository
      )
        .delete(secondStudentParent);
    }
    
    @Test
    public void deleteByStudentIdWhenNoLinks() {
      UUID studentId = UUID.randomUUID();
      
      when(
        studentParentRepository.findAllByStudentId(studentId)
      )
        .thenReturn(
          List.of()
        );
      
      studentParentService.deleteStudentParentsByStudentId(studentId);
      
      verify(
        studentParentRepository,
        never()
      )
        .delete(
          any(StudentParent.class)
        );
    }
    
    @Test
    public void deleteByParentIdSuccessfully() {
      UUID parentId = UUID.randomUUID();
      
      StudentParent studentParent = StudentParentModelFactory.entity(
        UUID.randomUUID(),
        StudentModelFactory.ivanEntity(),
        ParentModelFactory.ivanEntity(),
        RelationType.GUARDIAN
      );
      
      when(
        studentParentRepository.findAllByParentId(parentId)
      )
        .thenReturn(
          List.of(studentParent)
        );
      
      studentParentService.deleteStudentParentsByParentId(parentId);
      
      verify(
        studentParentRepository
      )
        .delete(studentParent);
    }
    
    @Test
    public void deleteByParentIdWhenNoLinks() {
      UUID parentId = UUID.randomUUID();
      
      when(
        studentParentRepository.findAllByParentId(parentId)
      )
        .thenReturn(
          List.of()
        );
      
      studentParentService.deleteStudentParentsByParentId(parentId);
      
      verify(
        studentParentRepository,
        never()
      )
        .delete(
          any(StudentParent.class)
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
      
      StudentParent studentParent = StudentParentModelFactory.entity(
        id,
        StudentModelFactory.ivanEntity(),
        ParentModelFactory.ivanEntity(),
        RelationType.MOTHER
      );
      
      when(
        studentParentRepository.findById(id)
      )
        .thenReturn(
          Optional.of(studentParent)
        );
      
      StudentParent result = studentParentService.getStudentParentById(id);
      
      assertThat(
        result.getId()
      )
        .isEqualTo(id);
    }
    
    @Test
    public void studentParentNotFoundCommonException() {
      when(
        studentParentRepository.findById(
          any(UUID.class)
        )
      )
        .thenReturn(Optional.empty());
      
      assertThatThrownBy(() -> {
        studentParentService.getStudentParentById(
          UUID.randomUUID()
        );
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.STUDENT_PARENT_NOT_FOUND
        );
    }
    
    @Test
    public void getByStudentIdSuccessfully() {
      UUID studentId = UUID.randomUUID();
      
      Student student = StudentModelFactory.ivanEntity();
      student.setId(studentId);
      
      StudentParent studentParent = StudentParentModelFactory.entity(
        UUID.randomUUID(),
        student,
        ParentModelFactory.ivanEntity(),
        RelationType.MOTHER
      );
      
      when(
        studentService.getStudentById(studentId)
      )
        .thenReturn(student);
      
      when(
        studentParentRepository.findAllByStudentId(studentId)
      )
        .thenReturn(
          List.of(studentParent)
        );
      
      List<StudentParent> result = studentParentService.getStudentParentsByStudentId(studentId);
      
      assertThat(result)
        .containsExactly(studentParent);
    }
    
    @Test
    public void getByStudentIdWhenStudentNotFoundCommonException() {
      UUID studentId = UUID.randomUUID();
      
      when(
        studentService.getStudentById(studentId)
      )
        .thenThrow(
          new CommonException(
            ErrorCode.STUDENT_NOT_FOUND,
            "Student not found")
        );
      
      assertThatThrownBy(() -> {
        studentParentService.getStudentParentsByStudentId(studentId);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.STUDENT_NOT_FOUND
        );
      
      verify(
        studentParentRepository,
        never()
      )
        .findAllByStudentId(
          any(UUID.class)
        );
    }
    
  }
  //endregion Other
  
}