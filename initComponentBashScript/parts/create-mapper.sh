#!/bin/bash

function create_mapper() {
  local componentPath="$1/mapper"
  local javaAppPackagePath="$2"
  local javaDomainPackagePath="$2.domain"
  local componentName="$3"
  local componentNameAsCamel="$4"
  local isEmptyClasses="$5"

  mkdir -p "${componentPath}"

  if [ "${isEmptyClasses}" == "true" ]; then
    touch "${componentPath}/${componentName}Mapper.java"
  else
    cat > "${componentPath}/${componentName}Mapper.java" <<EOF
package ${javaDomainPackagePath}.${componentNameAsCamel}.mapper;

import ${javaAppPackagePath}._common.mapper.CommonMapper;
import ${javaDomainPackagePath}.${componentNameAsCamel}.entity.${componentName};
import ${javaDomainPackagePath}.${componentNameAsCamel}.model.request.${componentName}CreateModel;
import ${javaDomainPackagePath}.${componentNameAsCamel}.model.request.${componentName}UpdateModel;
import ${javaDomainPackagePath}.${componentNameAsCamel}.model.response.${componentName}IdModel;
import ${javaDomainPackagePath}.${componentNameAsCamel}.model.response.${componentName}Model;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ${componentName}Mapper {
  
  @NotNull
  public static ${componentName}Model toModelFromEntity(@NotNull ${componentName} ${componentNameAsCamel}) {
    ${componentName}Model model = new ${componentName}Model();
    
    CommonMapper.mapEntityFields(model, ${componentNameAsCamel});
    
    return model;
  }

  @NotNull
  public static ${componentName}IdModel toIdModelFromEntity(@NotNull ${componentName} ${componentNameAsCamel}) {
    ${componentName}IdModel model = new ${componentName}IdModel();

    CommonMapper.mapEntityId(model, ${componentNameAsCamel});

    return model;
  }
  
  public static void fillEntityBy${componentName}CreateModel(@NotNull ${componentName} ${componentNameAsCamel},
                                                             @NotNull ${componentName}CreateModel model) {
  }
  
  public static void fillEntityBy${componentName}UpdateModel(@NotNull ${componentName} ${componentNameAsCamel},
                                                             @NotNull ${componentName}UpdateModel model) {
  }
  
}
EOF
  fi
}
