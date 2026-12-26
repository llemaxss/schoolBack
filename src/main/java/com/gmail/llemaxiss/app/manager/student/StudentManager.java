package com.gmail.llemaxiss.app.manager.student;

import com.gmail.llemaxiss.app.domain.role.entity.Role;
import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.model.request.StudentCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public interface StudentManager {
  
  /**
   * Creates a new {@link Student} together with a new {@link UserProfile}
   * and assigns the {@link RoleType#STUDENT} role to the user
   *
   * @param model the creation request model
   *
   * @return the created {@link Student} entity
   */
  @NotNull
  Student createStudent(@NotNull StudentCreateModel model);
  
  /**
   * Deletes the {@link Student} together with the links to his parents,
   * revokes the {@link RoleType#STUDENT} role
   * and deletes the {@link UserProfile}, if it is not used by another {@link Role}
   *
   * @param id the student id
   */
  void deleteStudent(@NotNull UUID id);
  
}