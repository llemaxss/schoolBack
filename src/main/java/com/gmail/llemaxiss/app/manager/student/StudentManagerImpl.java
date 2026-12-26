package com.gmail.llemaxiss.app.manager.student;

import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.model.request.StudentCreateModel;
import com.gmail.llemaxiss.app.domain.student.service.StudentService;
import com.gmail.llemaxiss.app.domain.studentParent.service.StudentParentService;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.manager.userProfile.UserProfileManager;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Component
public class StudentManagerImpl implements StudentManager {
  
  private final StudentService studentService;
  
  private final StudentParentService studentParentService;
  
  private final UserProfileManager userProfileManager;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public Student createStudent(@NotNull StudentCreateModel model) {
    UserProfile userProfile = userProfileManager.createUserProfileWithRole(
      model.getUserProfile(),
      RoleType.STUDENT
    );
    
    return studentService.createStudent(userProfile, model);
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteStudent(@NotNull UUID id) {
    Student student = studentService.getStudentById(id);
    
    UserProfile userProfile = student.getUserProfile();
    
    studentParentService.deleteStudentParentsByStudentId(id);
    
    studentService.deleteStudent(id);
    
    userProfileManager.revokeRoleAndDeleteUnusedUserProfile(userProfile, RoleType.STUDENT);
  }
  
}