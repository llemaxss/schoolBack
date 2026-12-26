package com.gmail.llemaxiss.app.domain.student.service;

import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.model.request.StudentCreateModel;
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
   * Creates a new {@link Student} together with a new user profile
   * and assigns the {@link RoleType#STUDENT} role to the user
   *
   * @param model the creation request model
   *
   * @return the created {@link Student} entity
   */
  @NotNull
  Student createStudent(@NotNull StudentCreateModel model);
  
  /**
   * Deletes a {@link Student} by its id and revokes the {@link RoleType#STUDENT} role from the user
   * and deletes the user profile, if it is not used by another role
   *
   * @param id the student id
   */
  void deleteStudent(@NotNull UUID id);
  
}
