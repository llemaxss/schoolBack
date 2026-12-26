package com.gmail.llemaxiss.app.domain.academicYear.service;

import com.gmail.llemaxiss.app.domain.academicYear.entity.AcademicYear;
import com.gmail.llemaxiss.app.domain.academicYear.model.request.AcademicYearCreateModel;
import com.gmail.llemaxiss.app.domain.academicYear.model.request.AcademicYearUpdateModel;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public interface AcademicYearService {
  
  /**
   * Get {@link AcademicYear} by id
   *
   * @param id of {@link AcademicYear} to be found
   *
   * @return {@link AcademicYear}
   */
  @NotNull
  AcademicYear getAcademicYearById(@NotNull UUID id);
  
  /**
   * Get all {@link AcademicYear} ordered by the start date
   *
   * @return list of {@link AcademicYear}
   */
  @NotNull
  List<AcademicYear> getAcademicYears();
  
  /**
   * Get the {@link AcademicYear} that includes today
   *
   * @return current {@link AcademicYear}
   */
  @NotNull
  AcademicYear getCurrentAcademicYear();
  
  /**
   * Creates a new {@link AcademicYear}
   *
   * @param model the creation request model
   *
   * @return the created {@link AcademicYear} entity
   */
  @NotNull
  AcademicYear createAcademicYear(@NotNull AcademicYearCreateModel model);
  
  /**
   * Updates an existing {@link AcademicYear}
   *
   * @param id    the academic year id
   * @param model the update request model
   *
   * @return the updated {@link AcademicYear} entity
   */
  @NotNull
  AcademicYear updateAcademicYear(@NotNull UUID id, @NotNull AcademicYearUpdateModel model);
  
  /**
   * Deletes an {@link AcademicYear} by its id
   *
   * @param id the academic year id
   */
  void deleteAcademicYear(@NotNull UUID id);
  
}