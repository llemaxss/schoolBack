package com.gmail.llemaxiss.app.domain.parent.service;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.service.CommonService;
import com.gmail.llemaxiss.app.domain.parent.mapper.ParentMapper;
import com.gmail.llemaxiss.app.domain.parent.repository.ParentRepository;
import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.model.request.ParentCreateModel;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class ParentServiceImpl extends CommonService implements ParentService {

  private final ParentRepository parentRepository;
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional(readOnly = true)
  public Parent getParentById(@NotNull UUID id) {
    Optional<Parent> parentOptional = parentRepository.findById(id);
    
    if (parentOptional.isEmpty()) {
      String message = String.format("Parent by id %s not found", id);
      
      throw new CommonException(ErrorCode.PARENT_NOT_FOUND, message);
    }
    
    return parentOptional.get();
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @NotNull
  @Transactional
  public Parent createParent(@NotNull UserProfile userProfile, @NotNull ParentCreateModel model) {
    Parent parent = new Parent();
    
    ParentMapper.fillEntityByParentCreateModel(parent, model);
    
    parent.setUserProfile(userProfile);
    
    parent = parentRepository.save(parent);
    
    log.info("Parent created successfully with id: {}", parent.getId());
    
    return parent;
  }
  
  /**
   * {@inheritDoc}
   */
  @Override
  @Transactional
  public void deleteParent(@NotNull UUID id) {
    log.info("Deleting Parent with id: {}", id);
    
    Parent parent = getParentById(id);
    
    parentRepository.delete(parent);
    
    log.info("Parent deleted successfully with id: {}", id);
  }
  
}
