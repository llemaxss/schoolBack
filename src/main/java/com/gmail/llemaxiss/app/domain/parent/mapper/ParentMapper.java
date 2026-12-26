package com.gmail.llemaxiss.app.domain.parent.mapper;

import com.gmail.llemaxiss.app._common.mapper.CommonMapper;
import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentCreateModel;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentUpdateModel;
import com.gmail.llemaxiss.app.domain.parent.model.response.ParentIdModel;
import com.gmail.llemaxiss.app.domain.parent.model.response.ParentModel;
import com.gmail.llemaxiss.app.domain.userProfile.mapper.UserProfileMapper;
import com.gmail.llemaxiss.app.domain.userProfile.model.response.UserProfileModel;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ParentMapper {
  
  @NotNull
  public static ParentModel toModelFromEntity(@NotNull Parent parent) {
    ParentModel model = new ParentModel();
    
    CommonMapper.mapEntityFields(model, parent);
    
    UserProfileModel userProfileModel = UserProfileMapper.toModelFromEntity(
      parent.getUserProfile()
    );
    
    model.setUserProfile(userProfileModel);
    
    return model;
  }
  
  @NotNull
  public static ParentIdModel toIdModelFromEntity(@NotNull Parent parent) {
    ParentIdModel model = new ParentIdModel();
    
    CommonMapper.mapEntityId(model, parent);
    
    return model;
  }
  
  public static void fillEntityByParentCreateModel(@NotNull Parent parent,
                                                   @NotNull ParentCreateModel model) {
  }
  
  public static void fillEntityByParentUpdateModel(@NotNull Parent parent,
                                                   @NotNull ParentUpdateModel model) {
  }
  
}
