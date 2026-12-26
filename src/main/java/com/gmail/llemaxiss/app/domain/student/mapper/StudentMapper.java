package com.gmail.llemaxiss.app.domain.student.mapper;

import com.gmail.llemaxiss.app._common.mapper.CommonMapper;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.model.request.StudentCreateModel;
import com.gmail.llemaxiss.app.domain.student.model.request.StudentUpdateModel;
import com.gmail.llemaxiss.app.domain.student.model.response.StudentIdModel;
import com.gmail.llemaxiss.app.domain.student.model.response.StudentModel;
import com.gmail.llemaxiss.app.domain.userProfile.mapper.UserProfileMapper;
import com.gmail.llemaxiss.app.domain.userProfile.model.response.UserProfileModel;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class StudentMapper {
  
  @NotNull
  public static StudentModel toModelFromEntity(@NotNull Student student) {
    StudentModel model = new StudentModel();
    
    CommonMapper.mapEntityFields(model, student);
    
    UserProfileModel userProfileModel = UserProfileMapper.toModelFromEntity(
      student.getUserProfile()
    );
    
    model.setUserProfile(userProfileModel);
    
    return model;
  }
  
  @NotNull
  public static StudentIdModel toIdModelFromEntity(@NotNull Student student) {
    StudentIdModel model = new StudentIdModel();
    
    CommonMapper.mapEntityId(model, student);
    
    return model;
  }
  
  public static void fillEntityByStudentCreateModel(@NotNull Student student,
                                                    @NotNull StudentCreateModel model) {
  }
  
  public static void fillEntityByStudentUpdateModel(@NotNull Student student,
                                                    @NotNull StudentUpdateModel model) {
  }
  
}
