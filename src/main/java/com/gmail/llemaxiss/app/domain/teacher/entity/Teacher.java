package com.gmail.llemaxiss.app.domain.teacher.entity;

import com.gmail.llemaxiss.app._common.entity.CommonEntity;
import com.gmail.llemaxiss.app._common.hibernateFilter.util.softDelete.SoftDeletedHibernateFilterConstants;
import com.gmail.llemaxiss.app.domain.userProfile.entity.UserProfile;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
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
@Table(name = TABLE_PREFIX + "teacher")
public class Teacher extends CommonEntity {
  
  @NotNull
  @OneToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(
    name = "user_profile_id",
    referencedColumnName = "id",
    nullable = false
  )
  @Filters({
    @Filter(name = SoftDeletedHibernateFilterConstants.FILTER_NAME)
  })
  private UserProfile userProfile;
  
}
