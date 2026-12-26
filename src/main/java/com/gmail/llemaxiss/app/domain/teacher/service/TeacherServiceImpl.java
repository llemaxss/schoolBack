package com.gmail.llemaxiss.app.domain.teacher.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.service.CommonService;
import com.gmail.llemaxiss.app.domain.teacher.entity.Teacher;
import com.gmail.llemaxiss.app.domain.teacher.mapper.TeacherMapper;
import com.gmail.llemaxiss.app.domain.teacher.model.request.TeacherCreateModel;
import com.gmail.llemaxiss.app.domain.teacher.repository.TeacherRepository;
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
public class TeacherServiceImpl extends CommonService implements TeacherService {

  private final TeacherRepository teacherRepository;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Teacher getTeacherById(@NotNull UUID id) {
    Optional<Teacher> teacherOptional = teacherRepository.findById(id);
    
    if (teacherOptional.isEmpty()) {
      String message = String.format("Teacher by id %s not found", id);
      
      throw new CommonException(ErrorCode.TEACHER_NOT_FOUND, message);
    }
    
    return teacherOptional.get();
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public Teacher createTeacher(@NotNull UserProfile userProfile, @NotNull TeacherCreateModel model) {
    Teacher teacher = new Teacher();
    
    TeacherMapper.fillEntityByTeacherCreateModel(teacher, model);
    
    teacher.setUserProfile(userProfile);
    
    teacher = teacherRepository.save(teacher);
    
    log.info("Teacher created successfully with id: {}", teacher.getId());
    
    return teacher;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteTeacher(@NotNull UUID id) {
    log.info("Deleting Teacher with id: {}", id);
    
    Teacher teacher = getTeacherById(id);
    
    teacherRepository.delete(teacher);
    
    log.info("Teacher deleted successfully with id: {}", id);
  }
  
}
