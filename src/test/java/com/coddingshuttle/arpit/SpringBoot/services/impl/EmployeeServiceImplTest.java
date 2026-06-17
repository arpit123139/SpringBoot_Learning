package com.coddingshuttle.arpit.SpringBoot.services.impl;

import com.coddingshuttle.arpit.SpringBoot.dto.EmployeeDto;
import com.coddingshuttle.arpit.SpringBoot.entities.Employee;
import com.coddingshuttle.arpit.SpringBoot.exceptions.ResourceNotFoundException;
import com.coddingshuttle.arpit.SpringBoot.repositories.EmployeeRepository;
import com.coddingshuttle.arpit.SpringBoot.services.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Spy
    private ModelMapper modelMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee mockEmployee;

    private EmployeeDto mockEmployeeDto;

    @BeforeEach
    void setUp(){
        mockEmployee = Employee.builder()
                .id(1L)
                .email("anuj@gmail.com")
                .name("Anuj")
                .salary(200L)
                .build();

        mockEmployeeDto=modelMapper.map(mockEmployee,EmployeeDto.class);
    }



    @Test
    void testCreateNewEmployee_WhenEmployeeIsNotPresent_ThenReturnEmployeeDto(){

        //Assign
        when(employeeRepository.findByEmail(anyString())).thenReturn(List.of());
        when(employeeRepository.save(any(Employee.class))).thenReturn(mockEmployee);

        //Act
       EmployeeDto employeeDto= employeeService.createNewEmployee(mockEmployeeDto);

       //Asset
        assertThat(employeeDto).isNotNull();
        assertThat(employeeDto.getEmail()).isEqualTo(mockEmployee.getEmail());

        //Capture the arguement passed to the stubbed method

        ArgumentCaptor<Employee> employeeArgumentCaptor= ArgumentCaptor.forClass(Employee.class);
        verify(employeeRepository).save(employeeArgumentCaptor.capture());

        Employee capturedEmployee = employeeArgumentCaptor.getValue();
        assertThat(capturedEmployee.getEmail()).isEqualTo(mockEmployee.getEmail());



    }
    @Test
    void testCreateNewEmployee_whenAttemptingToCreateEmployeeWithExistingEmail_thenThrowException() {
//        arrange
        when(employeeRepository.findByEmail(mockEmployeeDto.getEmail())).thenReturn(List.of(mockEmployee));
//        act and assert

        assertThatThrownBy(() -> employeeService.createNewEmployee(mockEmployeeDto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Employee already exists with email: "+mockEmployee.getEmail());

        verify(employeeRepository).findByEmail(mockEmployeeDto.getEmail());
        verify(employeeRepository, never()).save(any());
    }


    @Test
    void testGetEmployeeById_WhenEmployeeIdisPresent_ThenReturnEmployeeDto(){

        //Assign
        Long id = mockEmployee.getId();
        when(employeeRepository.findById(id)).thenReturn(Optional.of(mockEmployee)); //stubbing

        //Act
        EmployeeDto employeeDto = employeeService.getEmployeeById(id);
        assertThat(employeeDto).isNotNull();
        assertThat(employeeDto.getId()).isEqualTo(id);
        assertThat(employeeDto.getEmail()).isEqualTo(mockEmployee.getEmail());
        verify(employeeRepository, only()).findById(id);

    }

    @Test
    void testGetEmployeeById_whenEmployeeIsNotPresent_thenThrowException() {
//        arrange
        when(employeeRepository.findById(anyLong())).thenReturn(Optional.empty());
//        act and assert

        assertThatThrownBy(() -> employeeService.getEmployeeById(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Employee not found with id: 1");

        verify(employeeRepository).findById(1L);
    }

    @Test
    void testUpdateEmployee_whenEmployeeDoesNotExists_thenThrowException() {
        //aRRANGE
        when(employeeRepository.findById(anyLong())).thenReturn(Optional.empty());
        //act and assert
        assertThatThrownBy(()->employeeService.updateEmployee(1l,mockEmployeeDto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Employee not found with id: " + 1l);
    }

    @Test
    void testUpdateEmployee_whenAttemptingToUpdateEmail_thenThrowException() {

        //assign
        when(employeeRepository.findById(mockEmployee.getId())).thenReturn(Optional.of(mockEmployee));
//        when(employeeRepository.save(any(Employee.class))).thenReturn(mockEmployee);
        //act
        mockEmployeeDto.setEmail("b@gmail.com");
        assertThatThrownBy(()->employeeService.updateEmployee(mockEmployee.getId(),mockEmployeeDto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("The email of the employee cannot be updated");

        verify(employeeRepository).findById(mockEmployee.getId());
        verify(employeeRepository,never()).save(mockEmployee);
    }

    @Test
    void testUpdateEmployee_whenValidEmployee_thenUpdateEmployee() {

        //assign
        when(employeeRepository.findById(mockEmployee.getId())).thenReturn(Optional.of(mockEmployee));
        when(employeeRepository.save(any(Employee.class))).thenReturn(mockEmployee);
        //act
        mockEmployeeDto.setName("ARPIT");
        EmployeeDto employeeDto=employeeService.updateEmployee(mockEmployee.getId(),mockEmployeeDto);

        //assert
        assertThat(employeeDto.getName()).isEqualTo("ARPIT");
        verify(employeeRepository).findById(mockEmployee.getId());
        verify(employeeRepository).save(mockEmployee);

    }



}