package com.gmail.llemaxiss.app._common.studentParent.modelFactory;

import com.gmail.llemaxiss.app.domain.parent.entity.Parent;
import com.gmail.llemaxiss.app.domain.parent.model.response.ParentIdModel;
import com.gmail.llemaxiss.app.domain.student.entity.Student;
import com.gmail.llemaxiss.app.domain.student.model.response.StudentIdModel;
import com.gmail.llemaxiss.app.domain.studentParent.entity.StudentParent;
import com.gmail.llemaxiss.app.domain.studentParent.enums.RelationType;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentCreateModel;
import com.gmail.llemaxiss.app.domain.studentParent.model.request.StudentParentUpdateModel;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public final class StudentParentModelFactory {
  
  public StudentParentModelFactory() {
  }
  
  public static StudentParentCreateModel motherCreateModel(@NotNull UUID studentId,
                                                           @NotNull UUID parentId) {
    StudentIdModel student = new StudentIdModel();
    student.setId(studentId);
    
    ParentIdModel parent = new ParentIdModel();
    parent.setId(parentId);
    
    return createModel(student, parent, RelationType.MOTHER);
  }
  
  public static StudentParentUpdateModel fatherUpdateModel() {
    return updateModel(UUID.randomUUID(), RelationType.FATHER);
  }
  
  public static StudentParent entity(@NotNull UUID id,
                                     @NotNull Student student,
                                     @NotNull Parent parent,
                                     @NotNull RelationType relationType) {
    StudentParent studentParent = new StudentParent();
    
    studentParent.setId(id);
    
    studentParent.setStudent(student);
    studentParent.setParent(parent);
    
    studentParent.setRelationType(relationType);
    
    return studentParent;
  }
  
  public static StudentParentCreateModel createModel(@NotNull StudentIdModel student,
                                                     @NotNull ParentIdModel parent,
                                                     @NotNull RelationType relationType) {
    StudentParentCreateModel model = new StudentParentCreateModel();
    
    model.setStudent(student);
    model.setParent(parent);
    
    model.setRelationType(relationType);
    
    return model;
  }
  
  public static StudentParentUpdateModel updateModel(@NotNull UUID id,
                                                     @NotNull RelationType relationType) {
    StudentParentUpdateModel model = new StudentParentUpdateModel();
    
    model.setId(id);
    
    model.setRelationType(relationType);
    
    return model;
  }
  
}