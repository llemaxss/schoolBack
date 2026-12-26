package com.gmail.llemaxiss.app.domain.schoolClass.repository;

import com.gmail.llemaxiss.app._common.repository.CommonRepository;
import com.gmail.llemaxiss.app.domain.schoolClass.entity.SchoolClass;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SchoolClassRepository extends CommonRepository<SchoolClass> {
  
  @NotNull
  Page<SchoolClass> findAllByAcademicYearId(@NotNull UUID academicYearId, @NotNull Pageable pageable);
  
  boolean existsByAcademicYearIdAndNumberAndLetter(@NotNull UUID academicYearId,
                                                   @NotNull Integer number,
                                                   @NotBlank String letter);
  
  boolean existsByAcademicYearIdAndNumberAndLetterAndIdNot(@NotNull UUID academicYearId,
                                                           @NotNull Integer number,
                                                           @NotBlank String letter,
                                                           @NotNull UUID id);
  
}