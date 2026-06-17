package com.coddingshuttle.arpit.SpringBoot.controllers;

import com.coddingshuttle.arpit.SpringBoot.dto.EmployeeDto;
import com.coddingshuttle.arpit.SpringBoot.entities.Employee;
import com.coddingshuttle.arpit.SpringBoot.repositories.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@AutoConfigureWebTestClient(timeout = "100000")
//@Transactional
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//Because the default @SpringBootTest mode does not start a real web server.
//By default, Spring Boot uses a mock application context for tests, so there is no embedded server listening on a port.
class EmployeeControllerIT {

    @Autowired
    WebTestClient webTestClient;

    private Employee testEmployee;

    private EmployeeDto testEmployeeDto;

    @Autowired
    private EmployeeRepository employeeRepository;



    @BeforeEach
    void setup(){
        testEmployee = Employee.builder()
                .email("anuj@gmail.com")
                .name("Anuj")
                .salary(200L)
                .build();

        testEmployeeDto = EmployeeDto.builder()
                .email("anuj@gmail.com")
                .name("Anuj")
                .salary(200L)
                .build();
         employeeRepository.deleteAll();

    }

    @Test
    void testGetEmployeeById_success() {
        Employee savedEmployee = employeeRepository.save(testEmployee);
        System.out.println("ID **************" +savedEmployee.getId());
        webTestClient.get()
                .uri("/employees/{id}", savedEmployee.getId())
                .exchange()
                .expectStatus().isOk()
                .expectBody(EmployeeDto.class)
                .value(employeeDto -> {
                    assertThat(employeeDto.getEmail()).isEqualTo(savedEmployee.getEmail());
                    assertThat(employeeDto.getId()).isEqualTo(savedEmployee.getId());
                });
    }

    @Test
    void testGetEmployeeById_Failure() {
        webTestClient.get()
                .uri("/employees/200")
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testCreateNewEmployee_whenEmployeeAlreadyExists_thenThrowException() {
        Employee savedEmployee = employeeRepository.save(testEmployee);

        webTestClient.post()
                .uri("/employees")
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().is5xxServerError();
    }

    @Test
    void testCreateNewEmployee_whenEmployeeDoesNotExists_thenCreateEmployee() {
        webTestClient.post()
                .uri("/employees")
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.email").isEqualTo(testEmployeeDto.getEmail())
                .jsonPath("$.name").isEqualTo(testEmployeeDto.getName());
    }

    @Test
    void testUpdateEmployee_whenEmployeeDoesNotExsist_thenThrowErrpr(){
        webTestClient.put()
                .uri("/employees/200")
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testUpdateEmployee_whenEmployeeExsistWithDifferentEmail_thenThrowError(){

        Employee savedEmployee = employeeRepository.save(testEmployee);
        testEmployeeDto.setEmail("b@gmail.com");
        webTestClient.put()
                .uri("/employees/{id}",savedEmployee.getId())
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().is5xxServerError();
    }

    @Test
    void testUpdateEmployee_whenEmployeeExsist_thenReturnUpdatedEmployee(){

        Employee savedEmployee = employeeRepository.save(testEmployee);
        testEmployeeDto.setName("Arpit");
        webTestClient.put()
                .uri("/employees/{id}",savedEmployee.getId())
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.name").isEqualTo("Arpit");
    }

    @Test
    void testDeleteEmployee_whenEmployeeDoesNotExsist_thenThrowErrpr(){
        webTestClient.delete()
                .uri("/employees/200")
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testDeleteEmployee_whenEmployeeExsist_thenSuccess(){
        Employee savedEmployee = employeeRepository.save(testEmployee);

        webTestClient.delete()
                .uri("/employees/{id}",savedEmployee.getId())
                .exchange()
                .expectStatus().isNoContent()
                .expectBody(Void.class);
    }
}