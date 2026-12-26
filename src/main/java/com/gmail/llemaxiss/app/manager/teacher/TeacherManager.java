package com.gmail.llemaxiss.app.manager.teacher;

import com.gmail.llemaxiss.app.domain.role.entity.Role;
import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.teacher.entity.Teacher;
import com.gmail.llemaxiss.app.domain.teacher.model.request.TeacherCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public interface TeacherManager {
  
  /**
   * Creates a new {@link Teacher} together with a new {@link UserProfile}
   * and assigns the {@link RoleType#TEACHER} role to the user
   *
   * @param model the creation request model
   *
   * @return the created {@link Teacher} entity
   */
  @NotNull
  Teacher createTeacher(@NotNull TeacherCreateModel model);
  
  /**
   * Deletes the {@link Teacher} together with the links to his children,
   * revokes the {@link RoleType#TEACHER} role
   * and deletes the {@link UserProfile}, if it is not used by another {@link Role}
   *
   * @param id the student id
   */
  void deleteTeacher(@NotNull UUID id);
  
}
