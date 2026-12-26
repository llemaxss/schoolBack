package com.gmail.llemaxiss.app._common.parent.modelFactory;

import com.gmail.llemaxiss.app._common.userProfile.modelFactory.UserProfileModelFactory;
import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.domain.userProfile.model.request.UserProfileCreateModel;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class ParentModelFactory {
  
  public ParentModelFactory() {
  }
  
  public static Parent ivanEntity() {
    return entity(
      UUID.randomUUID(),
      UserProfileModelFactory.ivanEntity()
    );
  }
  
  public static ParentCreateModel ivanCreateModel() {
    return createModel(
      UserProfileModelFactory.ivanCreateModel()
    );
  }
  
  public static Parent entity(@NotNull UUID id, @NotNull UserProfile userProfile) {
    Parent parent = new Parent();
    
    parent.setId(id);
    
    parent.setUserProfile(userProfile);
    
    return parent;
  }
  
  public static ParentCreateModel createModel(@NotNull UserProfileCreateModel userProfile) {
    ParentCreateModel model = new ParentCreateModel();
    
    model.setUserProfile(userProfile);
    
    return model;
  }
  
}
