package com.gmail.llemaxiss.app.domain.studentParent.manager;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public interface StudentParentManager {
  
  /**
   * Deletes the student together with all links to his parents
   *
   * @param id the student id
   */
  void deleteStudent(@NotNull UUID id);
  
  /**
   * Deletes the parent together with all links to his students
   *
   * @param id the parent id
   */
  void deleteParent(@NotNull UUID id);
  
}
