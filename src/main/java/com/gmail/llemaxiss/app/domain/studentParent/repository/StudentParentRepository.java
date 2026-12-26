package com.gmail.llemaxiss.app.domain.studentParent.repository;

import com.gmail.llemaxiss.app._common.repository.CommonRepository;
import com.gmail.llemaxiss.app.domain.studentParent.entity.StudentParent;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentParentRepository extends CommonRepository<StudentParent> {
  
  Optional<StudentParent> findByStudentIdAndParentId(@NotNull UUID studentId, @NotNull UUID parentId);
  
  boolean existsByStudentIdAndParentId(@NotNull UUID studentId, @NotNull UUID parentId);
  
  List<StudentParent> findAllByStudentId(@NotNull UUID studentId);
  
  List<StudentParent> findAllByParentId(@NotNull UUID parentId);
  
}
