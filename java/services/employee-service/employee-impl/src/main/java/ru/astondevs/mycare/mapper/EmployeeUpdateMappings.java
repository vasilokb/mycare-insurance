package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapping;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.CLASS)
@Mapping(target = "firstName", source = "personalInfo.firstName")
@Mapping(target = "lastName", source = "personalInfo.lastName")
@Mapping(target = "middleName", source = "personalInfo.middleName")
@Mapping(target = "birthDate", source = "personalInfo.birthDate")
@Mapping(target = "gender", source = "personalInfo.gender")
@Mapping(target = "operatingMode", source = "personalInfo.operatingMode")
@Mapping(target = "email", source = "contactInfo.email")
@Mapping(target = "workEmail", source = "contactInfo.workEmail")
@Mapping(target = "employeePassport", expression = "java(mapPassport(request.passportInfo(), employee))")
@Mapping(target = "employeeAddress", expression = "java(mapAddresses(request.addressInfo(), employee))")
@Mapping(target = "employeeContactNumber", expression = "java(mapContacts(request.contactInfo(), employee))")
public @interface EmployeeUpdateMappings {
}
