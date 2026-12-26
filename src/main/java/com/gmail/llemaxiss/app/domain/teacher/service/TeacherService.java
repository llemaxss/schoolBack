package com.gmail.llemaxiss.app.domain.teacher.service;

import com.gmail.llemaxiss.app.domain.teacher.entity.Teacher;
import com.gmail.llemaxiss.app.domain.teacher.model.request.TeacherCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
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
   * Creates a new {@link Teacher}
   *
   * @param userProfile the already created user profile of the student
   * @param model       the creation request model
   *
   * @return the created {@link Teacher} entity
   */
  @NotNull
  Teacher createTeacher(@NotNull UserProfile userProfile, @NotNull TeacherCreateModel model);
  
  /**
   * Deletes a {@link Teacher} by its id
   *
   * @param id the teacher id
   */
  void deleteTeacher(@NotNull UUID id);
  
}
