package com.example.demo.employee;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;
import static org.mockito.BDDMockito.willThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = EmployeeController.class)
@AutoConfigureMockMvc(addFilters = false)
class EmployeeControllerTest {

    @Autowired
    MockMvc mvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockBean
    EmployeeService employeeService;

    @Test
    void listEmployees_returnsArray() throws Exception {
        Employee e1 = new Employee("Ada", "Lovelace", "ada@example.com");
        Employee e2 = new Employee("Grace", "Hopper", "grace@example.com");
        given(employeeService.listEmployees()).willReturn(List.of(e1, e2));

        mvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].email").value("ada@example.com"))
                .andExpect(jsonPath("$[1].email").value("grace@example.com"));
    }

    @Test
    void createEmployee_returns201() throws Exception {
        Employee created = new Employee("Linus", "Torvalds", "linus@example.com");
        given(employeeService.createEmployee(any(Employee.class))).willReturn(created);

        mvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Employee("Linus", "Torvalds", "linus@example.com"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("linus@example.com"));
    }

    @Test
    void delete_missing_returns404() throws Exception {
        willThrow(new EmployeeNotFoundException(123L)).given(employeeService).deleteEmployee(eq(123L));

        mvc.perform(delete("/api/employees/123"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("NOT_FOUND"));
    }

    @Test
    void delete_existing_returns204() throws Exception {
        willDoNothing().given(employeeService).deleteEmployee(eq(1L));

        mvc.perform(delete("/api/employees/1"))
                .andExpect(status().isNoContent());
    }
}

