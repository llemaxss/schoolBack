package com.gmail.llemaxiss.app.domain.studentParent.mapper;

import com.gmail.llemaxiss.app._common.mapper.CommonMapper;
import com.gmail.llemaxiss.app.domain.parent.mapper.ParentMapper;
import com.gmail.llemaxiss.app.domain.parent.model.response.ParentIdModel;
import com.gmail.llemaxiss.app.domain.student.mapper.StudentMapper;
import com.gmail.llemaxiss.app.domain.student.model.response.StudentIdModel;
import com.gmail.llemaxiss.app.domain.studentParent.entity.StudentParent;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentCreateModel;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentUpdateModel;
import com.gmail.llemaxiss.app.domain.studentParent.model.response.StudentParentIdModel;
import com.gmail.llemaxiss.app.domain.studentParent.model.response.StudentParentModel;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class StudentParentMapper {
  
  @NotNull
  public static StudentParentModel toModelFromEntity(@NotNull StudentParent studentParent) {
    StudentParentModel model = new StudentParentModel();
    
    CommonMapper.mapEntityFields(model, studentParent);
    
    StudentIdModel studentIdModel = StudentMapper.toIdModelFromEntity(
      studentParent.getStudent()
    );
    
    ParentIdModel parentIdModel = ParentMapper.toIdModelFromEntity(
      studentParent.getParent()
    );
    
    model.setStudent(studentIdModel);
    model.setParent(parentIdModel);
    
    model.setRelationType(studentParent.getRelationType());
    
    return model;
  }

  @NotNull
  public static StudentParentIdModel toIdModelFromEntity(@NotNull StudentParent studentParent) {
    StudentParentIdModel model = new StudentParentIdModel();

    CommonMapper.mapEntityId(model, studentParent);

    return model;
  }
  
  public static void fillEntityByStudentParentCreateModel(@NotNull StudentParent studentParent,
                                                          @NotNull StudentParentCreateModel model) {
    studentParent.setRelationType(model.getRelationType());
  }
  
  public static void fillEntityByStudentParentUpdateModel(@NotNull StudentParent studentParent,
                                                          @NotNull StudentParentUpdateModel model) {
    studentParent.setRelationType(model.getRelationType());
  }
  
}
