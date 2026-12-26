package com.gmail.llemaxiss.app.domain.student.service;

import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.model.request.StudentCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public interface StudentService {
  
  /**
   * Get {@link Student} by id
   *
   * @param id of {@link Student} to be found
   *
   * @return {@link Student}
   */
  @NotNull
  Student getStudentById(@NotNull UUID id);
  
  /**
   * Creates a new {@link Student} for the user profile
   *
   * @param userProfile the already created user profile of the student
   * @param model       the creation request model
   *
   * @return the created {@link Student} entity
   */
  @NotNull
  Student createStudent(@NotNull UserProfile userProfile, @NotNull StudentCreateModel model);
  
  /**
   * Deletes a {@link Student} by its id
   *
   * @param id the student id
   */
  void deleteStudent(@NotNull UUID id);
  
}
