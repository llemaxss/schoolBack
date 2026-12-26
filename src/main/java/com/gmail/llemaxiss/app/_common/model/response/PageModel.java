package com.gmail.llemaxiss.app._common.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@NoArgsConstructor
@ToString
@Getter
@Setter
@Schema(description = "A page of items")
public class PageModel<T> {
  
  @Schema(description = "Items of the page")
  private List<T> content;
  
  @Schema(description = "Page number, starts from 0", example = "0")
  private int page;
  
  @Schema(description = "Page size", example = "20")
  private int size;
  
  @Schema(description = "Total number of items", example = "42")
  private long totalElements;
  
  @Schema(description = "Total number of pages", example = "3")
  private int totalPages;
  
  @Schema(description = "Whether there is a next page", example = "true")
  private boolean hasNext;
  
}