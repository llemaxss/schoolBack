package com.gmail.llemaxiss.app.domain.userRole.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.service.CommonService;
import com.gmail.llemaxiss.app.domain.role.entity.Role;
import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.role.service.RoleService;
import com.gmail.llemaxiss.app.domain.user.entity.User;
import com.gmail.llemaxiss.app.domain.user.service.UserService;
import com.gmail.llemaxiss.app.domain.userRole.entity.UserRole;
import com.gmail.llemaxiss.app.domain.userRole.repository.UserRoleRepository;
import jakarta.validation.constraints.NotNull;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

@RequiredArgsConstructor
@Slf4j
@Service
public class UserRoleServiceImpl extends CommonService implements UserRoleService {

  private final UserService userService;

  private final RoleService roleService;
  
  private final UserRoleRepository userRoleRepository;

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasRoleType(@NotNull RoleType roleType) {
    User user = userService.getCurrentUser();

    return hasRoleType(user, roleType);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasRoleType(@NotNull UUID userId, @NotNull RoleType roleType) {
    User user = userService.getUserById(userId);

    return hasAllRoleTypes(user, Collections.singleton(roleType));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasRoleType(@NotNull User user, @NotNull RoleType roleType) {
    return hasAllRoleTypes(user, Collections.singleton(roleType));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAnyRoleType(@NotNull Collection<RoleType> roleTypes) {
    User user = userService.getCurrentUser();

    return hasAnyRoleType(user, roleTypes);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAnyRoleType(@NotNull UUID userId, @NotNull Collection<RoleType> roleTypes) {
    User user = userService.getUserById(userId);

    return hasAnyRoleType(user, roleTypes);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAnyRoleType(@NotNull User user, @NotNull Collection<RoleType> roleTypes) {
    Set<RoleType> userRoleTypes = getUserRoleTypes(user);

    return userRoleTypes.stream()
      .anyMatch(roleTypes::contains);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAllRoleTypes(@NotNull Collection<RoleType> roleTypes) {
    User user = userService.getCurrentUser();

    return hasAllRoleTypes(user, roleTypes);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAllRoleTypes(@NotNull UUID userId, @NotNull Collection<RoleType> roleTypes) {
    User user = userService.getUserById(userId);

    return hasAllRoleTypes(user, roleTypes);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAllRoleTypes(@NotNull User user, @NotNull Collection<RoleType> roleTypes) {
    Set<RoleType> userRoleTypes = getUserRoleTypes(user);

    return userRoleTypes.containsAll(roleTypes);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Set<RoleType> getUserRoleTypes(@NotNull UUID userId) {
    User user = userService.getUserById(userId);

    return getUserRoleTypes(user);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Set<RoleType> getUserRoleTypes(@NotNull User user) {
    Set<UserRole> userRoles = user.getUserRoles();

    if (CollectionUtils.isEmpty(userRoles)) {
      return new HashSet<>();
    }

    return userRoles.stream()
      .map(UserRole::getRole)
      .map(Role::getType)
      .collect(Collectors.toSet());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasRole(@NotNull UUID roleId) {
    return hasAllRoleIds(Collections.singleton(roleId));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasRole(@NotNull UUID userId, @NotNull UUID roleId) {
    return hasAllRoleIds(userId, Collections.singleton(roleId));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasRole(@NotNull User user, @NotNull UUID roleId) {
    return hasAllRoleIds(user, Collections.singleton(roleId));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasRole(@NotNull Role role) {
    return hasAllRoles(Collections.singleton(role));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasRole(@NotNull UUID userId, @NotNull Role role) {
    return hasAllRoles(userId, Collections.singleton(role));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasRole(@NotNull User user, @NotNull Role role) {
    return hasAllRoles(user, Collections.singleton(role));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAnyRoleIds(@NotNull Collection<UUID> roleIds) {
    User user = userService.getCurrentUser();

    return hasAnyRoleIds(user, roleIds);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAnyRoleIds(@NotNull UUID userId, @NotNull Collection<UUID> roleIds) {
    User user = userService.getUserById(userId);

    return hasAnyRoleIds(user, roleIds);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAnyRoleIds(@NotNull User user, @NotNull Collection<UUID> roleIds) {
    if (CollectionUtils.isEmpty(user.getUserRoles())) {
      return false;
    }

    return user.getUserRoles()
      .stream()
      .map(UserRole::getRole)
      .map(Role::getId)
      .anyMatch(roleIds::contains);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAnyRole(@NotNull Collection<Role> roles) {
    User user = userService.getCurrentUser();

    return hasAnyRole(user, roles);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAnyRole(@NotNull UUID userId, @NotNull Collection<Role> roles) {
    User user = userService.getUserById(userId);

    return hasAnyRole(user, roles);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAnyRole(@NotNull User user, @NotNull Collection<Role> roles) {
    if (CollectionUtils.isEmpty(user.getUserRoles())) {
      return false;
    }

    return user.getUserRoles()
      .stream()
      .map(UserRole::getRole)
      .anyMatch(roles::contains);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAllRoleIds(@NotNull Collection<UUID> roleIds) {
    User user = userService.getCurrentUser();

    return hasAllRoleIds(user, roleIds);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAllRoleIds(@NotNull UUID userId, @NotNull Collection<UUID> roleIds) {
    User user = userService.getUserById(userId);

    return hasAllRoleIds(user, roleIds);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAllRoleIds(@NotNull User user, @NotNull Collection<UUID> roleIds) {
    if (CollectionUtils.isEmpty(user.getUserRoles())) {
      return false;
    }

    return user.getUserRoles()
      .stream()
      .map(UserRole::getRole)
      .map(Role::getId)
      .allMatch(roleIds::contains);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAllRoles(@NotNull Collection<Role> roles) {
    User user = userService.getCurrentUser();

    return hasAllRoles(user, roles);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAllRoles(@NotNull UUID userId, @NotNull Collection<Role> roles) {
    User user = userService.getUserById(userId);

    return hasAllRoles(user, roles);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional(readOnly = true)
  public boolean hasAllRoles(@NotNull User user, @NotNull Collection<Role> roles) {
    if (CollectionUtils.isEmpty(user.getUserRoles())) {
      return false;
    }

    return user.getUserRoles()
      .stream()
      .map(UserRole::getRole)
      .allMatch(roles::contains);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Set<Role> getUserRoles(@NotNull UUID userId) {
    User user = userService.getUserById(userId);

    return user.getUserRoles()
      .stream()
      .map(UserRole::getRole)
      .collect(Collectors.toSet());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Set<User> getUsersByRoleType(@NotNull RoleType roleType) {
    Set<User> users = new HashSet<>();

    roleService.getRolesByType(roleType)
      .forEach(role -> {
        Set<User> usersByRole = getUsersByRole(role);

        users.addAll(usersByRole);
      });

    return users;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Set<User> getUsersByRole(@NotNull UUID roleId) {
    Role role = roleService.getRoleById(roleId);

    return getUsersByRole(role);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Set<User> getUsersByRole(@NotNull Role role) {
    if (CollectionUtils.isEmpty(role.getUserRoles())) {
      return new HashSet<>();
    }

    return role.getUserRoles()
      .stream()
      .map(UserRole::getUser)
      .collect(Collectors.toSet());
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void assignRoleType(@NotNull User user, @NotNull RoleType roleType) {
    Set<Role> roles = getRolesByTypeOrThrow(roleType);
    
    roles.forEach(role ->
      assignRole(user, role)
    );
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void assignRole(@NotNull User user, @NotNull Role role) {
    Optional<UserRole> userRoleOptional = userRoleRepository.findByUserIdAndRoleId(
      user.getId(), role.getId()
    );
    
    if (userRoleOptional.isPresent()) {
      log.info("User {} already has role {}", user.getId(), role.getId());
      return;
    }
    
    UserRole newUserRole = new UserRole();
    
    newUserRole.setUser(user);
    newUserRole.setRole(role);
    
    newUserRole = userRoleRepository.save(newUserRole);
    
    user.getUserRoles()
      .add(newUserRole);
    
    log.info("Role {} assigned to user {}", role.getId(), user.getId());
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void revokeRoleType(@NotNull User user, @NotNull RoleType roleType) {
    Set<Role> roles = getRolesByTypeOrThrow(roleType);
    
    roles.forEach(role ->
      revokeRole(user, role)
    );
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void revokeRole(@NotNull User user, @NotNull Role role) {
    Optional<UserRole> userRoleOptional = userRoleRepository.findByUserIdAndRoleId(
      user.getId(), role.getId()
    );
    
    if (userRoleOptional.isEmpty()) {
      log.info("User {} does not have role {}", user.getId(), role.getId());
      return;
    }
    
    UserRole userRole = userRoleOptional.get();
    
    userRoleRepository.delete(userRole);
    user.getUserRoles()
      .remove(userRole);
    
    log.info("Role {} revoked from user {}", role.getId(), user.getId());
  }
  
  private Set<Role> getRolesByTypeOrThrow(@NotNull RoleType roleType) {
    Set<Role> roles = roleService.getRolesByType(roleType);
    
    if (CollectionUtils.isEmpty(roles)) {
      String message = String.format("Roles by type %s not found", roleType);
      
      throw new CommonException(ErrorCode.ROLE_NOT_FOUND, message);
    }
    
    return roles;
  }
  
}
