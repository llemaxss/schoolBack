package com.gmail.llemaxiss.app.studentParent.manager;

import com.gmail.llemaxiss.app.parent.service.ParentService;
import com.gmail.llemaxiss.app.student.service.StudentService;
import com.gmail.llemaxiss.app.studentParent.service.StudentParentService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Component
public class StudentParentManagerImpl implements StudentParentManager {
  
  private final StudentService studentService;
  
  private final ParentService parentService;
  
  private final StudentParentService studentParentService;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteStudent(@NotNull UUID id) {
    studentParentService.deleteStudentParentsByStudentId(id);
    
    studentService.deleteStudent(id);
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteParent(@NotNull UUID id) {
    studentParentService.deleteStudentParentsByParentId(id);
    
    parentService.deleteParent(id);
  }
  
}