package com.gmail.llemaxiss.app.domain.academicYear.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.service.CommonService;
import com.gmail.llemaxiss.app.domain.academicYear.entity.AcademicYear;
import com.gmail.llemaxiss.app.domain.academicYear.mapper.AcademicYearMapper;
import com.gmail.llemaxiss.app.domain.academicYear.model.request.AcademicYearCreateModel;
import com.gmail.llemaxiss.app.domain.academicYear.model.request.AcademicYearUpdateModel;
import com.gmail.llemaxiss.app.domain.academicYear.repository.AcademicYearRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class AcademicYearServiceImpl extends CommonService implements AcademicYearService {
  
  private static final Sort ACADEMIC_YEARS_SORT = Sort.by(
    Sort.Order.asc("dateStart")
  );
  
  private final AcademicYearRepository academicYearRepository;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public AcademicYear getAcademicYearById(@NotNull UUID id) {
    Optional<AcademicYear> academicYearOptional = academicYearRepository.findById(id);
    
    if (academicYearOptional.isEmpty()) {
      String message = String.format("AcademicYear by id %s not found", id);
      
      throw new CommonException(ErrorCode.ACADEMIC_YEAR_NOT_FOUND, message);
    }
    
    return academicYearOptional.get();
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public List<AcademicYear> getAcademicYears() {
    return academicYearRepository.findAll(ACADEMIC_YEARS_SORT);
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public AcademicYear getCurrentAcademicYear() {
    LocalDate today = LocalDate.now();
    
    Optional<AcademicYear> academicYearOptional = academicYearRepository.findByDate(today);
    
    if (academicYearOptional.isEmpty()) {
      String message = String.format("Current AcademicYear for date %s not found", today);
      
      throw new CommonException(ErrorCode.ACADEMIC_YEAR_CURRENT_NOT_FOUND, message);
    }
    
    return academicYearOptional.get();
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public AcademicYear createAcademicYear(@NotNull AcademicYearCreateModel model) {
    validateDates(model.getDateStart(), model.getDateEnd());
    validateNameUnique(model.getName());
    validatePeriodFree(model.getDateStart(), model.getDateEnd());
    
    AcademicYear academicYear = new AcademicYear();
    
    AcademicYearMapper.fillEntityByAcademicYearCreateModel(academicYear, model);
    
    academicYear = academicYearRepository.save(academicYear);
    
    log.info("AcademicYear created successfully with id: {}", academicYear.getId());
    
    return academicYear;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public AcademicYear updateAcademicYear(@NotNull UUID id, @NotNull AcademicYearUpdateModel model) {
    log.info("Updating AcademicYear with id: {}", id);
    
    AcademicYear academicYear = getAcademicYearById(id);
    
    validateDates(model.getDateStart(), model.getDateEnd());
    validateNameUnique(model.getName(), id);
    validatePeriodFree(model.getDateStart(), model.getDateEnd(), id);
    
    AcademicYearMapper.fillEntityByAcademicYearUpdateModel(academicYear, model);
    
    AcademicYear updatedAcademicYear = academicYearRepository.save(academicYear);
    
    log.info("AcademicYear updated successfully with id: {}", updatedAcademicYear.getId());
    
    return updatedAcademicYear;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteAcademicYear(@NotNull UUID id) {
    log.info("Deleting AcademicYear with id: {}", id);
    
    AcademicYear academicYear = getAcademicYearById(id);
    
    academicYearRepository.delete(academicYear);
    
    log.info("AcademicYear deleted successfully with id: {}", id);
  }
  
  private void validateDates(@NotNull LocalDate dateStart, @NotNull LocalDate dateEnd) {
    if (!dateEnd.isAfter(dateStart)) {
      String message = String.format(
        "AcademicYear end date %s must be after start date %s",
        dateEnd,
        dateStart
      );
      
      throw new CommonException(ErrorCode.ACADEMIC_YEAR_DATES_INVALID, message);
    }
  }
  
  private void validateNameUnique(@NotBlank String name) {
    boolean isExists = academicYearRepository.existsByName(name);
    
    throwIfNameExists(isExists, name);
  }
  
  private void validateNameUnique(@NotBlank String name, @NotNull UUID excludeId) {
    boolean isExists = academicYearRepository.existsByNameAndIdNot(name, excludeId);
    
    throwIfNameExists(isExists, name);
  }
  
  private void throwIfNameExists(boolean isExists, @NotBlank String name) {
    if (isExists) {
      String message = String.format("AcademicYear with name %s already exists", name);
      
      throw new CommonException(ErrorCode.ACADEMIC_YEAR_NAME_ALREADY_EXISTS, message);
    }
  }
  
  private void validatePeriodFree(@NotNull LocalDate dateStart, @NotNull LocalDate dateEnd) {
    throwIfPeriodOverlaps(
      academicYearRepository.existsOverlapping(dateStart, dateEnd),
      dateStart,
      dateEnd
    );
  }
  
  private void validatePeriodFree(@NotNull LocalDate dateStart,
                                  @NotNull LocalDate dateEnd,
                                  @NotNull UUID excludeId) {
    throwIfPeriodOverlaps(
      academicYearRepository.existsOverlappingExcludingId(dateStart, dateEnd, excludeId),
      dateStart,
      dateEnd
    );
  }
  
  private void throwIfPeriodOverlaps(boolean isOverlaps,
                                     @NotNull LocalDate dateStart,
                                     @NotNull LocalDate dateEnd) {
    if (isOverlaps) {
      String message = String.format(
        "AcademicYear period %s - %s overlaps with another academic year",
        dateStart,
        dateEnd
      );
      
      throw new CommonException(ErrorCode.ACADEMIC_YEAR_PERIOD_OVERLAPS, message);
    }
  }
  
}