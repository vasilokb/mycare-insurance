package ru.astondevs.mycare.utils.dto.models;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Employee;

@UtilityClass
public class EmployeeUtil {
    public static Employee getValidEmployee() {
         Employee employee = new Employee();
            employee.setEmail("test@mail.com");
        employee.setFirstName("Иван");
            employee.setLastName("Иванов");
            employee.setPosition("Менеджер");
        return employee;
    }
}
