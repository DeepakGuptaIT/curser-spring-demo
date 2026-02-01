package com.example.demo.employee;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class EmployeeDataLoader {

    @Bean
    ApplicationRunner loadDefaultEmployees(EmployeeRepository employeeRepository) {
        return args -> {
            if (employeeRepository.count() > 0) {
                return;
            }
            employeeRepository.saveAll(List.of(
                    new Employee("Ada", "Lovelace", "ada@example.com"),
                    new Employee("Grace", "Hopper", "grace@example.com"),
                    new Employee("Linus", "Torvalds", "linus@example.com")
            ));
        };
    }
}

