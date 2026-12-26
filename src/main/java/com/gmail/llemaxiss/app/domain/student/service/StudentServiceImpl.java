package com.gmail.llemaxiss.app.domain.student.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.service.CommonService;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.mapper.StudentMapper;
import com.gmail.llemaxiss.app.domain.student.model.request.StudentCreateModel;
import com.gmail.llemaxiss.app.domain.student.repository.StudentRepository;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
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
public class StudentServiceImpl extends CommonService implements StudentService {
  
  private final StudentRepository studentRepository;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Student getStudentById(@NotNull UUID id) {
    Optional<Student> studentOptional = studentRepository.findById(id);
    
    if (studentOptional.isEmpty()) {
      String message = String.format("Student by id %s not found", id);
      
      throw new CommonException(ErrorCode.STUDENT_NOT_FOUND, message);
    }
    
    return studentOptional.get();
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public Student createStudent(@NotNull UserProfile userProfile, @NotNull StudentCreateModel model) {
    Student student = new Student();
    
    StudentMapper.fillEntityByStudentCreateModel(student, model);
    
    student.setUserProfile(userProfile);
    
    student = studentRepository.save(student);
    
    log.info("Student created successfully with id: {}", student.getId());
    
    return student;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteStudent(@NotNull UUID id) {
    log.info("Deleting Student with id: {}", id);
    
    Student student = getStudentById(id);
    
    studentRepository.delete(student);
    
    log.info("Student deleted successfully with id: {}", id);
  }
  
}