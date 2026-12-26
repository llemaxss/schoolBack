package com.gmail.llemaxiss.app.domain.teacher.mapper;

import com.gmail.llemaxiss.app._common.mapper.CommonMapper;
import com.gmail.llemaxiss.app.domain.teacher.entity.Teacher;
import com.gmail.llemaxiss.app.domain.teacher.model.request.TeacherCreateModel;
import com.gmail.llemaxiss.app.domain.teacher.model.request.TeacherUpdateModel;
import com.gmail.llemaxiss.app.domain.teacher.model.response.TeacherIdModel;
import com.gmail.llemaxiss.app.domain.teacher.model.response.TeacherModel;
import com.gmail.llemaxiss.app.domain.userProfile.mapper.UserProfileMapper;
import com.gmail.llemaxiss.app.domain.userProfile.model.response.UserProfileModel;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class TeacherMapper {
  
  @NotNull
  public static TeacherModel toModelFromEntity(@NotNull Teacher teacher) {
    TeacherModel model = new TeacherModel();
    
    CommonMapper.mapEntityFields(model, teacher);
    
    UserProfileModel userProfileModel = UserProfileMapper.toModelFromEntity(
      teacher.getUserProfile()
    );
    
    model.setUserProfile(userProfileModel);
    
    return model;
  }
  
  @NotNull
  public static TeacherIdModel toIdModelFromEntity(@NotNull Teacher teacher) {
    TeacherIdModel model = new TeacherIdModel();
    
    CommonMapper.mapEntityId(model, teacher);
    
    return model;
  }
  
  public static void fillEntityByTeacherCreateModel(@NotNull Teacher teacher,
                                                    @NotNull TeacherCreateModel model) {
  }
  
  public static void fillEntityByTeacherUpdateModel(@NotNull Teacher teacher,
                                                    @NotNull TeacherUpdateModel model) {
  }
  
}
