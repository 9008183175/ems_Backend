package net.javatutorial.ems_backend.service.impl;

import lombok.AllArgsConstructor;
import net.javatutorial.ems_backend.dto.EmployeeDto;
import net.javatutorial.ems_backend.entity.Employee;
import net.javatutorial.ems_backend.exception.ResourceNotFoundException;
import net.javatutorial.ems_backend.mapper.EmployeeMapper;
import net.javatutorial.ems_backend.repository.EmployeeRepository;
import net.javatutorial.ems_backend.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
       Employee employee= EmployeeMapper.maptoEmployee(employeeDto);
       Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.maptoEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
       Employee employee = employeeRepository.findById(employeeId)
              // .map(EmployeeMapper::maptoEmployeeDto)
                .orElseThrow(()->
                        new ResourceNotFoundException("Employee is not exists with given id : " + employeeId));
        return EmployeeMapper.maptoEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee>  employees =employeeRepository.findAll();
        return employees.stream()
                .map((employee )-> EmployeeMapper.maptoEmployeeDto(employee))
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updatedEmployee(Long employeeId, EmployeeDto updatedEmployee) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(
                ()->new ResourceNotFoundException("Employee is not Exiests with given Id:  "+ employeeId)
        );

        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());
       Employee updatedEmployeeObj = employeeRepository.save(employee);

       return EmployeeMapper.maptoEmployeeDto(updatedEmployeeObj);
    }

    @Override
    public void deleteEmployee(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(
                () ->new ResourceNotFoundException("Employee is not exiests with given Id: "+employeeId)
        );

        employeeRepository.deleteById(employeeId);
    }


}
