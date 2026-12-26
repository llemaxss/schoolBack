package com.gmail.llemaxiss.app.domain.studentParent.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.service.CommonService;
import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.service.ParentService;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.service.StudentService;
import com.gmail.llemaxiss.app.domain.studentParent.entity.StudentParent;
import com.gmail.llemaxiss.app.domain.studentParent.mapper.StudentParentMapper;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentCreateModel;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentUpdateModel;
import com.gmail.llemaxiss.app.domain.studentParent.repository.StudentParentRepository;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class StudentParentServiceImpl extends CommonService implements StudentParentService {
  
  private final StudentParentRepository studentParentRepository;
  
  private final StudentService studentService;
  
  private final ParentService parentService;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public StudentParent getStudentParentById(@NotNull UUID id) {
    Optional<StudentParent> studentParentOptional = studentParentRepository.findById(id);
    
    if (studentParentOptional.isEmpty()) {
      String message = String.format("StudentParent by id %s not found", id);
      
      throw new CommonException(ErrorCode.STUDENT_PARENT_NOT_FOUND, message);
    }
    
    return studentParentOptional.get();
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public List<StudentParent> getStudentParentsByStudentId(@NotNull UUID studentId) {
    Student student = studentService.getStudentById(studentId);
    
    return studentParentRepository.findAllByStudentId(student.getId());
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public StudentParent createStudentParent(@NotNull StudentParentCreateModel model) {
    Student student = studentService.getStudentById(model.getStudent().getId());
    Parent parent = parentService.getParentById(model.getParent().getId());
    
    checkStudentParentNotExists(student.getId(), parent.getId());
    
    StudentParent studentParent = new StudentParent();
    
    studentParent.setStudent(student);
    studentParent.setParent(parent);
    
    StudentParentMapper.fillEntityByStudentParentCreateModel(studentParent, model);
    
    studentParent = studentParentRepository.save(studentParent);
    
    log.info("StudentParent created successfully with id: {}", studentParent.getId());
    
    return studentParent;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public StudentParent updateStudentParent(@NotNull UUID id, @NotNull StudentParentUpdateModel model) {
    log.info("Updating StudentParent with id: {}", id);
    
    StudentParent studentParent = getStudentParentById(id);
    
    StudentParentMapper.fillEntityByStudentParentUpdateModel(studentParent, model);
    
    StudentParent updatedStudentParent = studentParentRepository.save(studentParent);
    
    log.info("StudentParent updated successfully with id: {}", updatedStudentParent.getId());
    
    return updatedStudentParent;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteStudentParent(@NotNull UUID id) {
    log.info("Deleting StudentParent with id: {}", id);
    
    StudentParent studentParent = getStudentParentById(id);
    
    studentParentRepository.delete(studentParent);
    
    log.info("StudentParent deleted successfully with id: {}", id);
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteStudentParentsByStudentId(@NotNull UUID studentId) {
    List<StudentParent> studentParents = studentParentRepository.findAllByStudentId(studentId);
    
    studentParents.forEach(this::removeStudentParent);
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteStudentParentsByParentId(@NotNull UUID parentId) {
    List<StudentParent> studentParents = studentParentRepository.findAllByParentId(parentId);
    
    studentParents.forEach(this::removeStudentParent);
  }
  
  private void removeStudentParent(@NotNull StudentParent studentParent) {
    studentParentRepository.delete(studentParent);
  }
  
  private void checkStudentParentNotExists(@NotNull UUID studentId, @NotNull UUID parentId) {
    boolean isExists = studentParentRepository.existsByStudentIdAndParentId(studentId, parentId);
    
    if (isExists) {
      String message = String.format(
        "StudentParent for student %s and parent %s already exists",
        studentId,
        parentId
      );
      
      throw new CommonException(ErrorCode.STUDENT_PARENT_ALREADY_EXISTS, message);
    }
  }
  
}