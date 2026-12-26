package com.gmail.llemaxiss.app.domain.userRole.repository;

import com.gmail.llemaxiss.app._common.repository.CommonRepository;
import com.gmail.llemaxiss.app.domain.userRole.entity.UserRole;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRoleRepository extends CommonRepository<UserRole> {
  
  @NotNull
  Optional<UserRole> findByUserIdAndRoleId(@NotNull UUID userId, @NotNull UUID roleId);
  
}