package com.gmail.llemaxiss.app._common.teacher.modelFactory;

import com.gmail.llemaxiss.app._common.userProfile.modelFactory.UserProfileModelFactory;
import com.gmail.llemaxiss.app.domain.teacher.entity.Teacher;
import com.gmail.llemaxiss.app.domain.teacher.model.request.TeacherCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.domain.userProfile.model.request.UserProfileCreateModel;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class TeacherModelFactory {
  
  public TeacherModelFactory() {
  }
  
  public static Teacher ivanEntity() {
    return entity(
      UUID.randomUUID(),
      UserProfileModelFactory.ivanEntity()
    );
  }
  
  public static TeacherCreateModel ivanCreateModel() {
    return createModel(
      UserProfileModelFactory.ivanCreateModel()
    );
  }
  
  public static Teacher entity(@NotNull UUID id, @NotNull UserProfile userProfile) {
    Teacher teacher = new Teacher();
    
    teacher.setId(id);
    
    teacher.setUserProfile(userProfile);
    
    return teacher;
  }
  
  public static TeacherCreateModel createModel(@NotNull UserProfileCreateModel userProfile) {
    TeacherCreateModel model = new TeacherCreateModel();
    
    model.setUserProfile(userProfile);
    
    return model;
  }
  
}
