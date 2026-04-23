package com.itk.EmployeeManagement.projection;

import com.fasterxml.jackson.annotation.JsonIgnore;

public interface EmployeeProjection {

    default String getFullName() {
        return getFirstName() + " " + getLastName();
    }

    String getPosition();
    String getDepartmentName();

    @JsonIgnore
    String getFirstName();

    @JsonIgnore
    String getLastName();
}