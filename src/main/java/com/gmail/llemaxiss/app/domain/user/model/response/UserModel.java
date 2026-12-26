package com.gmail.llemaxiss.app.domain.user.model.response;

import com.gmail.llemaxiss.app._common.model.response.CommonEntityModel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@NoArgsConstructor
@Getter
@Setter
@Schema(description = "Response model containing user information")
public class UserModel extends CommonEntityModel {
  
  @Schema(description = "User login", example = "admin")
  private String username;
  
  @Schema(description = "Is the user active", example = "true")
  private Boolean isActive;
  
  @Schema(
    description = "User authorities",
    example = "[\"ROLE_CREATE\", \"ROLE_UPDATE\"]"
  )
  private Collection<? extends GrantedAuthority> authorities;
  
}
