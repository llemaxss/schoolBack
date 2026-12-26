package com.gmail.llemaxiss.app.domain.academicYear.repository;

import com.gmail.llemaxiss.app._common.repository.CommonRepository;
import com.gmail.llemaxiss.app.domain.academicYear.entity.AcademicYear;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AcademicYearRepository extends CommonRepository<AcademicYear> {
  
  boolean existsByName(@NotBlank String name);
  
  boolean existsByNameAndIdNot(@NotBlank String name, @NotNull UUID id);
  
  @Query("""
    select
      count(ay) > 0
    from AcademicYear ay
    where ay.dateStart <= :dateEnd
      and ay.dateEnd >= :dateStart
  """)
  boolean existsOverlapping(@Param("dateStart") @NotNull LocalDate dateStart,
                            @Param("dateEnd") @NotNull LocalDate dateEnd);
  
  @Query("""
    select
      count(ay) > 0
    from AcademicYear ay
    where ay.dateStart <= :dateEnd
      and ay.dateEnd >= :dateStart
      and ay.id <> :excludeId
  """)
  boolean existsOverlappingExcludingId(@Param("dateStart") @NotNull LocalDate dateStart,
                                       @Param("dateEnd") @NotNull LocalDate dateEnd,
                                       @Param("excludeId") @NotNull UUID excludeId);
  
  @Query("""
    select
      ay
    from AcademicYear ay
    where ay.dateStart <= :date
      and ay.dateEnd >= :date
  """)
  Optional<AcademicYear> findByDate(@Param("date") @NotNull LocalDate date);
  
}