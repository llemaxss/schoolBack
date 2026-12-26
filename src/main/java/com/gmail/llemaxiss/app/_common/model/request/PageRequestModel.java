package com.gmail.llemaxiss.app._common.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import static com.gmail.llemaxiss.app._common.component.AppProperty.DEFAULT_PAGE_SIZE;
import static com.gmail.llemaxiss.app._common.component.AppProperty.MAX_PAGE_SIZE;

@NoArgsConstructor
@ToString
@Getter
@Setter
@Schema(description = "Pagination parameters")
public class PageRequestModel {
  
  @Schema(
    description = "Page number, starts from 0",
    example = "0",
    defaultValue = "0"
  )
  private int page = 0;
  
  @Schema(
    description = "Page size, from 1 to " + MAX_PAGE_SIZE,
    example = "20",
    defaultValue = "" + DEFAULT_PAGE_SIZE
  )
  private int size = DEFAULT_PAGE_SIZE;
  
}