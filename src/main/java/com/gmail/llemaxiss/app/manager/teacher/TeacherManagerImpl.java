package com.gmail.llemaxiss.app.manager.teacher;

import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.teacher.entity.Teacher;
import com.gmail.llemaxiss.app.domain.teacher.model.request.TeacherCreateModel;
import com.gmail.llemaxiss.app.domain.teacher.service.TeacherService;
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
public class TeacherManagerImpl implements TeacherManager {
  
  private final TeacherService teacherService;
  
  private final UserProfileManager userProfileManager;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public Teacher createTeacher(@NotNull TeacherCreateModel model) {
    UserProfile userProfile = userProfileManager.createUserProfileWithRole(
      model.getUserProfile(),
      RoleType.TEACHER
    );
    
    return teacherService.createTeacher(userProfile, model);
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteTeacher(@NotNull UUID id) {
    Teacher teacher = teacherService.getTeacherById(id);
    
    UserProfile userProfile = teacher.getUserProfile();
    
    teacherService.deleteTeacher(id);
    
    userProfileManager.revokeRoleAndDeleteUnusedUserProfile(userProfile, RoleType.TEACHER);
  }
  
}
