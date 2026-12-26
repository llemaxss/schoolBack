package com.gmail.llemaxiss.app.domain.academicYear.entity;

import com.gmail.llemaxiss.app._common.entity.CommonEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

import static com.gmail.llemaxiss.app._common.component.AppProperty.TABLE_PREFIX;

@NoArgsConstructor
@ToString(callSuper = true)
@Getter
@Setter
@Entity
@Table(name = TABLE_PREFIX + "academic_year")
public class AcademicYear extends CommonEntity {
  
  @NotBlank
  @Column(name = "name", nullable = false)
  private String name;
  
  @NotNull
  @Column(name = "date_start", nullable = false)
  private LocalDate dateStart;
  
  @NotNull
  @Column(name = "date_end", nullable = false)
  private LocalDate dateEnd;
  
}
