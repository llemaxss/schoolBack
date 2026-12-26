package com.gmail.llemaxiss.app.domain.parent.service;

import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public interface ParentService {
  
  /**
   * Get {@link Parent} by id
   *
   * @param id of {@link Parent} to be found
   *
   * @return {@link Parent}
   */
  @NotNull
  Parent getParentById(@NotNull UUID id);
  
  /**
   * Creates a new {@link Parent}
   *
   * @param userProfile the already created user profile of the student
   * @param model       the creation request model
   *
   * @return the created {@link Parent} entity
   */
  @NotNull
  Parent createParent(@NotNull UserProfile userProfile, @NotNull ParentCreateModel model);
  
  /**
   * Deletes a {@link Parent} by its id
   *
   * @param id the parent id
   */
  void deleteParent(@NotNull UUID id);
  
}
