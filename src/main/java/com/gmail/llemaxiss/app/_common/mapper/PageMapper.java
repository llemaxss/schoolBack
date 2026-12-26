package com.gmail.llemaxiss.app._common.mapper;

import com.gmail.llemaxiss.app._common.model.response.PageModel;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.function.Function;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class PageMapper {
  
  @NotNull
  public static <E, M> PageModel<M> toModelFromPage(@NotNull Page<E> page,
                                                    @NotNull Function<E, M> itemMapper) {
    PageModel<M> model = new PageModel<>();
    
    List<M> content = page.getContent()
      .stream()
      .map(itemMapper)
      .toList();
    
    model.setContent(content);
    model.setPage(page.getNumber());
    model.setSize(page.getSize());
    model.setTotalElements(page.getTotalElements());
    model.setTotalPages(page.getTotalPages());
    model.setHasNext(page.hasNext());
    
    return model;
  }
  
}