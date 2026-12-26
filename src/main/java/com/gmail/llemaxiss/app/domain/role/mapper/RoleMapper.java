package com.gmail.llemaxiss.app.domain.role.mapper;

import com.gmail.llemaxiss.app._common.mapper.CommonMapper;
import com.gmail.llemaxiss.app.domain.role.entity.Role;
import com.gmail.llemaxiss.app.domain.role.model.request.RoleCreateModel;
import com.gmail.llemaxiss.app.domain.role.model.request.RoleUpdateModel;
import com.gmail.llemaxiss.app.domain.role.model.response.RoleModel;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class RoleMapper {

  @NotNull
  public static RoleModel toModelFromEntity(@NotNull Role role) {
    RoleModel roleModel = new RoleModel();
    
    CommonMapper.mapEntityFields(roleModel, role);
    
    roleModel.setName(role.getName());
    roleModel.setType(role.getType());
    
    return roleModel;
  }

  public static void fillEntityByRoleCreateModel(@NotNull Role role, @NotNull RoleCreateModel model) {
    role.setName(model.getName());
    role.setType(model.getType());
  }
  
  public static void fillEntityByRoleUpdateModel(@NotNull Role role, @NotNull RoleUpdateModel model) {
    role.setName(model.getName());
    role.setType(model.getType());
  }
}
