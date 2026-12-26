package com.gmail.llemaxiss.app.domain.userProfile.mapper;

import com.gmail.llemaxiss.app._common.mapper.CommonMapper;
import com.gmail.llemaxiss.app.domain.user.mapper.UserMapper;
import com.gmail.llemaxiss.app.domain.user.model.response.UserIdModel;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.domain.userProfile.model.request.UserProfileCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.model.request.UserProfileUpdateModel;
import com.gmail.llemaxiss.app.domain.userProfile.model.response.UserProfileIdModel;
import com.gmail.llemaxiss.app.domain.userProfile.model.response.UserProfileModel;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class UserProfileMapper {
  
  @NotNull
  public static UserProfileModel toModelFromEntity(@NotNull UserProfile userProfile) {
    UserProfileModel model = new UserProfileModel();
    
    CommonMapper.mapEntityFields(model, userProfile);
    
    UserIdModel userIdModel = UserMapper.toIdModelFromEntity(
      userProfile.getUser()
    );
    
    model.setUser(userIdModel);
    
    model.setFirstName(userProfile.getFirstName());
    model.setLastName(userProfile.getLastName());
    model.setMiddleName(userProfile.getMiddleName());
    model.setDateOfBirth(userProfile.getDateOfBirth());
    model.setGender(userProfile.getGender());
    
    return model;
  }
  
  @NotNull
  public static UserProfileIdModel toIdModelFromEntity(@NotNull UserProfile userProfile) {
    UserProfileIdModel model = new UserProfileIdModel();
    
    CommonMapper.mapEntityId(model, userProfile);
    
    return model;
  }
  
  public static void fillEntityByUserProfileCreateModel(@NotNull UserProfile userProfile,
                                                        @NotNull UserProfileCreateModel model) {
    userProfile.setFirstName(model.getFirstName());
    userProfile.setLastName(model.getLastName());
    userProfile.setMiddleName(model.getMiddleName());
    
    userProfile.setDateOfBirth(model.getDateOfBirth());
    
    userProfile.setGender(model.getGender());
  }
  
  public static void fillEntityByUserProfileUpdateModel(@NotNull UserProfile userProfile,
                                                        @NotNull UserProfileUpdateModel model) {
    userProfile.setFirstName(model.getFirstName());
    userProfile.setLastName(model.getLastName());
    userProfile.setMiddleName(model.getMiddleName());
    
    userProfile.setDateOfBirth(model.getDateOfBirth());
    
    userProfile.setGender(model.getGender());
  }
}
