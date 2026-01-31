package com.example.demo.employee;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
class EmployeeServiceTest {

    @Autowired
    EmployeeService employeeService;

    @Test
    void create_thenGet() {
        Employee created = employeeService.createEmployee(new Employee("Grace", "Hopper", "grace@example.com"));

        Employee loaded = employeeService.getEmployee(created.getId());

        assertThat(loaded.getEmail()).isEqualTo("grace@example.com");
        assertThat(loaded.getFirstName()).isEqualTo("Grace");
    }

    @Test
    void get_missing_throwsNotFound() {
        assertThatThrownBy(() -> employeeService.getEmployee(99999L))
                .isInstanceOf(EmployeeNotFoundException.class);
    }
}

