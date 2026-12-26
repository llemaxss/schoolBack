package com.gmail.llemaxiss.app.manager.parent;

import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentCreateModel;
import com.gmail.llemaxiss.app.domain.role.entity.Role;
import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public interface ParentManager {
  
  /**
   * Creates a new {@link Parent} together with a new {@link UserProfile}
   * and assigns the {@link RoleType#PARENT} role to the user
   *
   * @param model the creation request model
   *
   * @return the created {@link Parent} entity
   */
  @NotNull
  Parent createParent(@NotNull ParentCreateModel model);
  
  /**
   * Deletes the {@link Parent} together with the links to his children,
   * revokes the {@link RoleType#PARENT} role
   * and deletes the {@link UserProfile}, if it is not used by another {@link Role}
   *
   * @param id the student id
   */
  void deleteParent(@NotNull UUID id);
  
}
