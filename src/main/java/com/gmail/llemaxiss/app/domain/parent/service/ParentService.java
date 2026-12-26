package com.gmail.llemaxiss.app.domain.parent.service;

import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentCreateModel;
import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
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
   * Creates a new {@link Parent} together with a new user profile
   * and assigns the {@link RoleType#PARENT} role to the user
   *
   * @param model the creation request model
   *
   * @return the created {@link Parent} entity
   */
  @NotNull
  Parent createParent(@NotNull ParentCreateModel model);
  
  /**
   * Deletes a {@link Parent} by its id and revokes the {@link RoleType#PARENT} role from the user
   * and deletes the user profile, if it is not used by another role
   *
   * @param id the parent id
   */
  void deleteParent(@NotNull UUID id);
  
}
