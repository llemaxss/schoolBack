package com.gmail.llemaxiss.app.domain.schoolClass.mapper;

import com.gmail.llemaxiss.app._common.mapper.CommonMapper;
import com.gmail.llemaxiss.app.domain.academicYear.mapper.AcademicYearMapper;
import com.gmail.llemaxiss.app.domain.academicYear.model.response.AcademicYearIdModel;
import com.gmail.llemaxiss.app.domain.schoolClass.entity.SchoolClass;
import com.gmail.llemaxiss.app.domain.schoolClass.model.request.SchoolClassCreateModel;
import com.gmail.llemaxiss.app.domain.schoolClass.model.request.SchoolClassUpdateModel;
import com.gmail.llemaxiss.app.domain.schoolClass.model.response.SchoolClassIdModel;
import com.gmail.llemaxiss.app.domain.schoolClass.model.response.SchoolClassModel;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class SchoolClassMapper {
  
  @NotNull
  public static SchoolClassModel toModelFromEntity(@NotNull SchoolClass schoolClass) {
    SchoolClassModel model = new SchoolClassModel();
    
    CommonMapper.mapEntityFields(model, schoolClass);
    
    AcademicYearIdModel academicYearIdModel = AcademicYearMapper.toIdModelFromEntity(
      schoolClass.getAcademicYear()
    );
    
    model.setAcademicYear(academicYearIdModel);
    
    model.setNumber(schoolClass.getNumber());
    model.setLetter(schoolClass.getLetter());
    
    return model;
  }
  
  @NotNull
  public static SchoolClassIdModel toIdModelFromEntity(@NotNull SchoolClass schoolClass) {
    SchoolClassIdModel model = new SchoolClassIdModel();
    
    CommonMapper.mapEntityId(model, schoolClass);
    
    return model;
  }
  
  public static void fillEntityBySchoolClassCreateModel(@NotNull SchoolClass schoolClass,
                                                        @NotNull SchoolClassCreateModel model) {
    schoolClass.setNumber(model.getNumber());
    schoolClass.setLetter(model.getLetter());
  }
  
  public static void fillEntityBySchoolClassUpdateModel(@NotNull SchoolClass schoolClass,
                                                        @NotNull SchoolClassUpdateModel model) {
    schoolClass.setNumber(model.getNumber());
    schoolClass.setLetter(model.getLetter());
  }
  
}