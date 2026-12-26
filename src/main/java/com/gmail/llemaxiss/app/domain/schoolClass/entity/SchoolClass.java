package com.gmail.llemaxiss.app.domain.schoolClass.entity;

import com.gmail.llemaxiss.app._common.entity.CommonEntity;
import com.gmail.llemaxiss.app._common.hibernateFilter.util.softDelete.SoftDeletedHibernateFilterConstants;
import com.gmail.llemaxiss.app.domain.academicYear.entity.AcademicYear;
import com.gmail.llemaxiss.app.domain.schoolClass.service.SchoolClassService;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.Filters;

import static com.gmail.llemaxiss.app._common.component.AppProperty.TABLE_PREFIX;

@NoArgsConstructor
@ToString(callSuper = true)
@Getter
@Setter
@Entity
@Table(name = TABLE_PREFIX + "school_class")
public class SchoolClass extends CommonEntity {
  
  @NotNull
  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(
    name = "academic_year_id",
    referencedColumnName = "id",
    nullable = false
  )
  @Filters({
    @Filter(name = SoftDeletedHibernateFilterConstants.FILTER_NAME)
  })
  private AcademicYear academicYear;
  
  @NotNull
  @Column(name = "number", nullable = false)
  private Integer number;
  
  @NotBlank
  @Column(name = "letter", nullable = false, length = SchoolClassService.LETTER_LENGTH)
  private String letter;
  
}