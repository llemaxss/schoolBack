package com.gmail.llemaxiss.app.domain.schoolClass.service;

import com.gmail.llemaxiss.app._common.model.request.PageRequestModel;
import com.gmail.llemaxiss.app.domain.schoolClass.entity.SchoolClass;
import com.gmail.llemaxiss.app.domain.schoolClass.model.request.SchoolClassCreateModel;
import com.gmail.llemaxiss.app.domain.schoolClass.model.request.SchoolClassUpdateModel;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface SchoolClassService {
  
  int MIN_NUMBER = 1;
  
  int MAX_NUMBER = 11;
  
  int LETTER_LENGTH = 1;
  
  /**
   * Get {@link SchoolClass} by id
   *
   * @param id of {@link SchoolClass} to be found
   *
   * @return {@link SchoolClass}
   */
  @NotNull
  SchoolClass getSchoolClassById(@NotNull UUID id);
  
  /**
   * Get a page of {@link SchoolClass} of the academic year ordered by number and letter
   *
   * @param academicYearId the academic year id
   * @param pageRequest    the pagination parameters
   *
   * @return page of {@link SchoolClass}
   */
  @NotNull
  Page<SchoolClass> getSchoolClasses(@NotNull UUID academicYearId, @NotNull PageRequestModel pageRequest);
  
  /**
   * Creates a new {@link SchoolClass}
   *
   * @param model the creation request model
   *
   * @return the created {@link SchoolClass} entity
   */
  @NotNull
  SchoolClass createSchoolClass(@NotNull SchoolClassCreateModel model);
  
  /**
   * Updates an existing {@link SchoolClass}
   *
   * @param id    the school class id
   * @param model the update request model
   *
   * @return the updated {@link SchoolClass} entity
   */
  @NotNull
  SchoolClass updateSchoolClass(@NotNull UUID id, @NotNull SchoolClassUpdateModel model);
  
  /**
   * Deletes a {@link SchoolClass} by its id
   *
   * @param id the school class id
   */
  void deleteSchoolClass(@NotNull UUID id);
  
}