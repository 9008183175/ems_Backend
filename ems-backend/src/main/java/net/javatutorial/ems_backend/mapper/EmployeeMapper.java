package net.javatutorial.ems_backend.mapper;

import net.javatutorial.ems_backend.dto.EmployeeDto;
import net.javatutorial.ems_backend.entity.Employee;

public class EmployeeMapper {

    public static EmployeeDto maptoEmployeeDto (Employee employee){
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }

    public static Employee maptoEmployee(EmployeeDto employeeDto){
    return new Employee(
            employeeDto.getId(),
            employeeDto.getFirstName(),
            employeeDto.getLastName(),
            employeeDto.getEmail()
    );
    }
}
