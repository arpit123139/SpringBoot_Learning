package com.coddingshuttle.arpit.SpringBoot.repositories;

import com.coddingshuttle.arpit.SpringBoot.entities.Employee;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;


@DataJpaTest
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;
    private Employee employee;

    @BeforeEach
    void setup(){
        employee=Employee.builder()
                .name("Anuj")
                .email("a@gmail.com")
                .salary(100l)
                .build();
    }

    @Test
    void testFindByEmail_whenEmailIsValid_thenReturnEmployee(){
        //Arrange , Given
        employeeRepository.save(employee);
        //Act ,   When
        List<Employee> employeeList=employeeRepository.findByEmail(employee.getEmail());

        //Assert , Then
        Assertions.assertThat(employeeList).isNotNull();
        Assertions.assertThat(employeeList).isNotEmpty();
        Assertions.assertThat(employeeList.get(0).getEmail()).isEqualTo("a@gmail.com");
    }

    @Test
    void testFindByEmail_whenEmailIsNotFound_thenReturnEmployeeEmptyList(){

        //Arrange , Given
        // Not saving an Employee
        //Act ,   When
        List<Employee> employeeList=employeeRepository.findByEmail(employee.getEmail());

        //Assert , Then
        Assertions.assertThat(employeeList).isNotNull();
        Assertions.assertThat(employeeList).isEmpty();
    }
}