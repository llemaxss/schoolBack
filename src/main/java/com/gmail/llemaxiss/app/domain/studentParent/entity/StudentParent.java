package com.gmail.llemaxiss.app.domain.studentParent.entity;

import com.gmail.llemaxiss.app._common.entity.CommonEntity;
import com.gmail.llemaxiss.app._common.hibernateFilter.util.softDelete.SoftDeletedHibernateFilterConstants;
import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.studentParent.enums.RelationType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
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
@Table(name = TABLE_PREFIX + "student_parent")
public class StudentParent extends CommonEntity {
  
  @NotNull
  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(
    name = "student_id",
    referencedColumnName = "id",
    nullable = false
  )
  @Filters({
    @Filter(name = SoftDeletedHibernateFilterConstants.FILTER_NAME)
  })
  private Student student;
  
  @NotNull
  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(
    name = "parent_id",
    referencedColumnName = "id",
    nullable = false
  )
  @Filters({
    @Filter(name = SoftDeletedHibernateFilterConstants.FILTER_NAME)
  })
  private Parent parent;
  
  @NotNull
  @Column(name = "relation_type", nullable = false, length = 50)
  @Enumerated(EnumType.STRING)
  private RelationType relationType;
  
}
