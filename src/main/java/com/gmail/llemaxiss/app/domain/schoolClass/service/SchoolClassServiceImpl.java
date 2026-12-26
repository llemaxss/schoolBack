package com.gmail.llemaxiss.app.domain.schoolClass.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.model.request.PageRequestModel;
import com.gmail.llemaxiss.app._common.service.CommonService;
import com.gmail.llemaxiss.app._common.util.PageUtils;
import com.gmail.llemaxiss.app.domain.academicYear.entity.AcademicYear;
import com.gmail.llemaxiss.app.domain.academicYear.service.AcademicYearService;
import com.gmail.llemaxiss.app.domain.schoolClass.entity.SchoolClass;
import com.gmail.llemaxiss.app.domain.schoolClass.mapper.SchoolClassMapper;
import com.gmail.llemaxiss.app.domain.schoolClass.model.request.SchoolClassCreateModel;
import com.gmail.llemaxiss.app.domain.schoolClass.model.request.SchoolClassUpdateModel;
import com.gmail.llemaxiss.app.domain.schoolClass.repository.SchoolClassRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class SchoolClassServiceImpl extends CommonService implements SchoolClassService {
  
  private static final Sort SCHOOL_CLASSES_SORT = Sort.by(
    Sort.Order.asc("number"),
    Sort.Order.asc("letter")
  );
  
  private final SchoolClassRepository schoolClassRepository;
  
  private final AcademicYearService academicYearService;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public SchoolClass getSchoolClassById(@NotNull UUID id) {
    Optional<SchoolClass> schoolClassOptional = schoolClassRepository.findById(id);
    
    if (schoolClassOptional.isEmpty()) {
      String message = String.format("SchoolClass by id %s not found", id);
      
      throw new CommonException(ErrorCode.SCHOOL_CLASS_NOT_FOUND, message);
    }
    
    return schoolClassOptional.get();
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Page<SchoolClass> getSchoolClasses(@NotNull UUID academicYearId,
                                            @NotNull PageRequestModel pageRequest) {
    AcademicYear academicYear = academicYearService.getAcademicYearById(academicYearId);
    
    Pageable pageable = PageUtils.toPageable(pageRequest, SCHOOL_CLASSES_SORT);
    
    return schoolClassRepository.findAllByAcademicYearId(academicYear.getId(), pageable);
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public SchoolClass createSchoolClass(@NotNull SchoolClassCreateModel model) {
    UUID academicYearId = model.getAcademicYear()
      .getId();
    
    AcademicYear academicYear = academicYearService.getAcademicYearById(academicYearId);
    
    SchoolClass schoolClass = new SchoolClass();
    schoolClass.setAcademicYear(academicYear);
    
    SchoolClassMapper.fillEntityBySchoolClassCreateModel(schoolClass, model);
    
    normalizeLetter(schoolClass);
    
    validateNumber(schoolClass.getNumber());
    validateLetter(schoolClass.getLetter());
    
    validateUnique(
      academicYear.getId(),
      schoolClass.getNumber(),
      schoolClass.getLetter()
    );
    
    schoolClass = schoolClassRepository.save(schoolClass);
    
    log.info("SchoolClass created successfully with id: {}", schoolClass.getId());
    
    return schoolClass;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public SchoolClass updateSchoolClass(@NotNull UUID id, @NotNull SchoolClassUpdateModel model) {
    log.info("Updating SchoolClass with id: {}", id);
    
    SchoolClass schoolClass = getSchoolClassById(id);
    
    SchoolClassMapper.fillEntityBySchoolClassUpdateModel(schoolClass, model);
    
    normalizeLetter(schoolClass);
    
    validateNumber(schoolClass.getNumber());
    validateLetter(schoolClass.getLetter());
    
    validateUnique(
      schoolClass.getAcademicYear().getId(),
      schoolClass.getNumber(),
      schoolClass.getLetter(),
      id
    );
    
    SchoolClass updatedSchoolClass = schoolClassRepository.save(schoolClass);
    
    log.info("SchoolClass updated successfully with id: {}", updatedSchoolClass.getId());
    
    return updatedSchoolClass;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteSchoolClass(@NotNull UUID id) {
    log.info("Deleting SchoolClass with id: {}", id);
    
    SchoolClass schoolClass = getSchoolClassById(id);
    
    schoolClassRepository.delete(schoolClass);
    
    log.info("SchoolClass deleted successfully with id: {}", id);
  }
  
  /**
   * Trims the letter and brings it to the upper case
   */
  private void normalizeLetter(@NotNull SchoolClass schoolClass) {
    String letter = schoolClass.getLetter()
      .trim()
      .toUpperCase(Locale.ROOT);
    
    schoolClass.setLetter(letter);
  }
  
  private void validateNumber(@NotNull Integer number) {
    boolean isValid = number >= MIN_NUMBER && number <= MAX_NUMBER;
    
    if (!isValid) {
      String message = String.format(
        "SchoolClass number %d must be from %d to %d",
        number,
        MIN_NUMBER,
        MAX_NUMBER
      );
      
      throw new CommonException(ErrorCode.SCHOOL_CLASS_NUMBER_INVALID, message);
    }
  }
  
  private void validateLetter(@NotBlank String letter) {
    boolean isOneCharacter = letter.codePointCount(0, letter.length()) == LETTER_LENGTH;
    boolean isValid = isOneCharacter && Character.isLetter(letter.codePointAt(0));
    
    if (!isValid) {
      String message = String.format(
        "SchoolClass letter '%s' must be a single letter",
        letter
      );
      
      throw new CommonException(ErrorCode.SCHOOL_CLASS_LETTER_INVALID, message);
    }
  }
  
  private void validateUnique(@NotNull UUID academicYearId,
                              @NotNull Integer number,
                              @NotBlank String letter) {
    boolean isExists = schoolClassRepository.existsByAcademicYearIdAndNumberAndLetter(
      academicYearId, number, letter
    );
    
    throwIfExists(
      isExists,
      number,
      letter
    );
  }
  
  private void validateUnique(@NotNull UUID academicYearId,
                              @NotNull Integer number,
                              @NotBlank String letter,
                              @NotNull UUID excludeId) {
    boolean isExists = schoolClassRepository.existsByAcademicYearIdAndNumberAndLetterAndIdNot(
      academicYearId,
      number,
      letter,
      excludeId
    );
    
    throwIfExists(
      isExists,
      number,
      letter
    );
  }
  
  private void throwIfExists(boolean isExists, @NotNull Integer number, @NotBlank String letter) {
    if (isExists) {
      String message = String.format(
        "SchoolClass %d%s already exists in the academic year",
        number,
        letter
      );
      
      throw new CommonException(ErrorCode.SCHOOL_CLASS_ALREADY_EXISTS, message);
    }
  }
  
}