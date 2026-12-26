package com.gmail.llemaxiss.app.domain.academicYear.mapper;

import com.gmail.llemaxiss.app._common.mapper.CommonMapper;
import com.gmail.llemaxiss.app.domain.academicYear.entity.AcademicYear;
import com.gmail.llemaxiss.app.domain.academicYear.model.request.AcademicYearCreateModel;
import com.gmail.llemaxiss.app.domain.academicYear.model.request.AcademicYearUpdateModel;
import com.gmail.llemaxiss.app.domain.academicYear.model.response.AcademicYearIdModel;
import com.gmail.llemaxiss.app.domain.academicYear.model.response.AcademicYearModel;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AcademicYearMapper {
  
  @NotNull
  public static AcademicYearModel toModelFromEntity(@NotNull AcademicYear academicYear) {
    AcademicYearModel model = new AcademicYearModel();
    
    CommonMapper.mapEntityFields(model, academicYear);
    
    model.setName(academicYear.getName());
    model.setDateStart(academicYear.getDateStart());
    model.setDateEnd(academicYear.getDateEnd());
    
    return model;
  }

  @NotNull
  public static AcademicYearIdModel toIdModelFromEntity(@NotNull AcademicYear academicYear) {
    AcademicYearIdModel model = new AcademicYearIdModel();

    CommonMapper.mapEntityId(model, academicYear);

    return model;
  }
  
  public static void fillEntityByAcademicYearCreateModel(@NotNull AcademicYear academicYear,
                                                         @NotNull AcademicYearCreateModel model) {
    academicYear.setName(model.getName());
    
    academicYear.setDateStart(model.getDateStart());
    academicYear.setDateEnd(model.getDateEnd());
  }
  
  public static void fillEntityByAcademicYearUpdateModel(@NotNull AcademicYear academicYear,
                                                         @NotNull AcademicYearUpdateModel model) {
    academicYear.setName(model.getName());
    
    academicYear.setDateStart(model.getDateStart());
    academicYear.setDateEnd(model.getDateEnd());
  }
  
}
