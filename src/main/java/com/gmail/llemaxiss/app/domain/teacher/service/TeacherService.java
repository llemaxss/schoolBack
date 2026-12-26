package com.gmail.llemaxiss.app.domain.teacher.service;

import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.teacher.entity.Teacher;
import com.gmail.llemaxiss.app.domain.teacher.model.request.TeacherCreateModel;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public interface TeacherService {
  
  /**
   * Get {@link Teacher} by id
   *
   * @param id of {@link Teacher} to be found
   *
   * @return {@link Teacher}
   */
  @NotNull
  Teacher getTeacherById(@NotNull UUID id);
  
  /**
   * Creates a new {@link Teacher} together with a new user profile
   * and assigns the {@link RoleType#TEACHER} role to the user
   *
   * @param model the creation request model
   *
   * @return the created {@link Teacher} entity
   */
  @NotNull
  Teacher createTeacher(@NotNull TeacherCreateModel model);
  
  /**
   * Deletes a {@link Teacher} by its id and revokes the {@link RoleType#TEACHER} role from the user
   * and deletes the user profile, if it is not used by another role
   *
   * @param id the teacher id
   */
  void deleteTeacher(@NotNull UUID id);
  
}
