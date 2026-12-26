package com.gmail.llemaxiss.app._common.util;

import com.gmail.llemaxiss.app._common.enums.ErrorCode;
import com.gmail.llemaxiss.app._common.exception.model.response.CommonException;
import com.gmail.llemaxiss.app._common.model.request.PageRequestModel;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import static com.gmail.llemaxiss.app._common.component.AppProperty.MAX_PAGE_SIZE;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class PageUtils {
  
  /**
   * Validates the pagination parameters and builds {@link Pageable}
   *
   * @param model the pagination parameters of the request
   * @param sort  the sort fixed by the endpoint
   *
   * @return {@link Pageable} for the repository
   */
  @NotNull
  public static Pageable toPageable(@NotNull PageRequestModel model, @NotNull Sort sort) {
    boolean isPageValid = model.getPage() >= 0;
    
    boolean isSizeValid = model.getSize() >= 1
      && model.getSize() <= MAX_PAGE_SIZE;
    
    if (!isPageValid || !isSizeValid) {
      String message = String.format(
        "Invalid page params: page=%d (min 0), size=%d (from 1 to %d)",
        model.getPage(),
        model.getSize(),
        MAX_PAGE_SIZE
      );
      
      throw new CommonException(ErrorCode.PAGE_PARAMS_INVALID, message);
    }
    
    return PageRequest.of(model.getPage(), model.getSize(), sort);
  }
  
}