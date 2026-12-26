package com.gmail.llemaxiss.app._common.student.modelFactory;

import com.gmail.llemaxiss.app._common.userProfile.modelFactory.UserProfileModelFactory;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.model.request.StudentCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.domain.userProfile.model.request.UserProfileCreateModel;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public final class StudentModelFactory {
  
  public StudentModelFactory() {
  }
  
  public static Student ivanEntity() {
    return entity(
      UUID.randomUUID(),
      UserProfileModelFactory.ivanEntity()
    );
  }
  
  public static StudentCreateModel ivanCreateModel() {
    return createModel(
      UserProfileModelFactory.ivanCreateModel()
    );
  }
  
  public static Student entity(@NotNull UUID id, @NotNull UserProfile userProfile) {
    Student student = new Student();
    
    student.setId(id);
    
    student.setUserProfile(userProfile);
    
    return student;
  }
  
  public static StudentCreateModel createModel(@NotNull UserProfileCreateModel userProfile) {
    StudentCreateModel model = new StudentCreateModel();
    
    model.setUserProfile(userProfile);
    
    return model;
  }
  
}