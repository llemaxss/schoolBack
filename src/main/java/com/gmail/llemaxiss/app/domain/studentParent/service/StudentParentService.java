package com.gmail.llemaxiss.app.domain.studentParent.service;

import com.gmail.llemaxiss.app.domain.studentParent.entity.StudentParent;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentCreateModel;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentUpdateModel;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public interface StudentParentService {
  
  /**
   * Get {@link StudentParent} by id
   *
   * @param id of {@link StudentParent} to be found
   *
   * @return {@link StudentParent}
   */
  @NotNull
  StudentParent getStudentParentById(@NotNull UUID id);
  
  /**
   * Get all {@link StudentParent} links of the student
   *
   * @param studentId id of the student
   *
   * @return list of {@link StudentParent}, empty if the student has no parents
   */
  @NotNull
  List<StudentParent> getStudentParentsByStudentId(@NotNull UUID studentId);
  
  /**
   * Links a parent to a student
   *
   * @param model the creation request model
   *
   * @return the created {@link StudentParent} entity
   */
  @NotNull
  StudentParent createStudentParent(@NotNull StudentParentCreateModel model);
  
  /**
   * Updates an existing {@link StudentParent}
   *
   * @param id    the link id
   * @param model the update request model
   *
   * @return the updated {@link StudentParent} entity
   */
  @NotNull
  StudentParent updateStudentParent(@NotNull UUID id, @NotNull StudentParentUpdateModel model);
  
  /**
   * Deletes a {@link StudentParent} link by its id
   *
   * @param id the link id
   */
  void deleteStudentParent(@NotNull UUID id);
  
  /**
   * Deletes all {@link StudentParent} links of the student
   *
   * @param studentId the student id
   */
  void deleteStudentParentsByStudentId(@NotNull UUID studentId);
  
  /**
   * Deletes all {@link StudentParent} links of the parent
   *
   * @param parentId the parent id
   */
  void deleteStudentParentsByParentId(@NotNull UUID parentId);
  
}
