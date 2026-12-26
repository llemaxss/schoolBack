package com.gmail.llemaxiss.app.unit.parent.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.parent.modelFactory.ParentModelFactory;
import com.gmail.llemaxiss.app._common.userProfile.modelFactory.UserProfileModelFactory;
import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentCreateModel;
import com.gmail.llemaxiss.app.domain.parent.repository.ParentRepository;
import com.gmail.llemaxiss.app.domain.parent.service.ParentServiceImpl;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import com.gmail.llemaxiss.app.unit._common.CommonServiceImplTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ParentServiceImplTest extends CommonServiceImplTest {
  
  @Mock
  private ParentRepository parentRepository;
  
  @Spy
  @InjectMocks
  private ParentServiceImpl parentService;
  
  @BeforeEach
  public void setUp() throws Exception {
    setUpEntityManager(parentService);
  }
  
  //region Create
  @Nested
  class Create {
    
    @Test
    public void createSuccessfully() {
      UserProfile userProfile = UserProfileModelFactory.ivanEntity();
      
      ParentCreateModel model = ParentModelFactory.ivanCreateModel();
      
      Parent savedParent = ParentModelFactory.entity(UUID.randomUUID(), userProfile);
      
      when(
        parentRepository.save(
          any(Parent.class)
        )
      )
        .thenReturn(savedParent);
      
      Parent result = parentService.createParent(userProfile, model);
      
      assertThat(result)
        .isNotNull();
      
      assertThat(
        result.getId()
      )
        .isEqualTo(savedParent.getId());
      
      assertThat(
        result.getUserProfile()
      )
        .isSameAs(userProfile);
    }
    
  }
  //endregion Create
  
  //region Delete
  @Nested
  class Delete {
    
    @Test
    public void deleteSuccessfully() {
      UUID id = UUID.randomUUID();
      
      Parent parent = ParentModelFactory.ivanEntity();
      parent.setId(id);
      
      doReturn(parent)
        .when(parentService)
        .getParentById(id);
      
      parentService.deleteParent(id);
      
      verify(
        parentService
      )
        .getParentById(id);
      
      verify(
        parentRepository
      )
        .delete(parent);
    }
    
    @Test
    public void deleteWhenParentNotFoundCommonException() {
      UUID id = UUID.randomUUID();
      
      when(
        parentRepository.findById(id)
      )
        .thenReturn(Optional.empty());
      
      assertThatThrownBy(() -> {
        parentService.deleteParent(id);
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.PARENT_NOT_FOUND
        );
      
      verify(
        parentRepository,
        never()
      )
        .delete(
          any(Parent.class)
        );
    }
    
  }
  //endregion Delete
  
  //region Other
  @Nested
  class Other {
    
    @Test
    public void getByIdSuccessfully() {
      UUID id = UUID.randomUUID();
      
      Parent parent = ParentModelFactory.ivanEntity();
      parent.setId(id);
      
      when(
        parentRepository.findById(id)
      )
        .thenReturn(
          Optional.of(parent)
        );
      
      Parent result = parentService.getParentById(id);
      
      assertThat(result)
        .isNotNull();
      
      assertThat(
        result.getId()
      )
        .isEqualTo(id);
    }
    
    @Test
    public void parentNotFoundCommonException() {
      when(
        parentRepository.findById(
          any(UUID.class)
        )
      )
        .thenReturn(Optional.empty());
      
      assertThatThrownBy(() -> {
        parentService.getParentById(
          UUID.randomUUID()
        );
      })
        .isInstanceOf(CommonException.class)
        .hasFieldOrPropertyWithValue(
          ERROR_CODE_FIELD,
          ErrorCode.PARENT_NOT_FOUND
        );
    }
    
  }
  //endregion Other
  
}