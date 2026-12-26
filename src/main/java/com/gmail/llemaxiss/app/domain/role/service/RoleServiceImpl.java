package com.gmail.llemaxiss.app.domain.role.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.service.CommonService;
import com.gmail.llemaxiss.app.domain.role.entity.Role;
import com.gmail.llemaxiss.app.domain.role.enums.RoleType;
import com.gmail.llemaxiss.app.domain.role.mapper.RoleMapper;
import com.gmail.llemaxiss.app.domain.role.model.request.RoleCreateModel;
import com.gmail.llemaxiss.app.domain.role.model.request.RoleUpdateModel;
import com.gmail.llemaxiss.app.domain.role.repository.RoleRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@RequiredArgsConstructor
@Service
public class RoleServiceImpl extends CommonService implements RoleService {

  private final RoleRepository roleRepository;

  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Role getRoleById(@NotNull UUID id) {
    Optional<Role> roleOptional = roleRepository.findById(id);

    if (roleOptional.isEmpty()) {
      String message = String.format("Role by id %s not found", id);
      
      throw new CommonException(ErrorCode.ROLE_NOT_FOUND, message);
    }

    return roleOptional.get();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Set<Role> getRolesByType(@NotNull RoleType roleType) {
    return roleRepository.findByType(roleType);
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public Role createRole(@NotNull RoleCreateModel model) {
    validateExistsByName(model.getName());
    
    Role newRole = new Role();
    
    RoleMapper.fillEntityByRoleCreateModel(newRole, model);
    
    newRole = roleRepository.save(newRole);
    
    log.info("Role created successfully with id: {}", newRole.getId());
    
    return newRole;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public Role updateRole(@NotNull UUID id, @NotNull RoleUpdateModel model) {
    log.info("Updating Role with id: {}", id);
    
    Role role = getRoleById(id);
    
    boolean isNameChanged = !role.getName().equalsIgnoreCase(model.getName());
    
    if (isNameChanged) {
      validateExistsByName(model.getName());
    }
    
    RoleMapper.fillEntityByRoleUpdateModel(role, model);
    
    Role updatedRole = roleRepository.save(role);
    
    log.info("Role updated successfully with id: {}", updatedRole.getId());
    
    return updatedRole;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteRole(@NotNull UUID id) {
    log.info("Deleting Role with id: {}", id);
    
    Role role = getRoleById(id);
    
    roleRepository.delete(role);
    
    log.info("Role deleted successfully with id: {}", id);
  }
  
  private void validateExistsByName(@NotBlank String name) {
    boolean isExistsByName = roleRepository.existsByName(name);
    
    if (isExistsByName) {
      String message = String.format("Role with name %s already exists", name);
      
      throw new CommonException(ErrorCode.ROLE_NAME_ALREADY_EXISTS, message);
    }
  }
  
}
