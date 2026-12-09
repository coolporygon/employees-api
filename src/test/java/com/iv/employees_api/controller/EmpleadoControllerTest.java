package com.iv.employees_api.controller;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.iv.employees_api.exception.ResourceNotFoundException;
import com.iv.employees_api.model.Empleado;
import com.iv.employees_api.service.EmpleadoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmpleadoController.class)
public class EmpleadoControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmpleadoService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Empleado sampleEmpleado;

    @BeforeEach
    void setUp() {
        sampleEmpleado = new Empleado();
        sampleEmpleado.setId(1L);
        sampleEmpleado.setPrimerNombre("Juan");
        sampleEmpleado.setApellidoPaterno("Pérez");
        sampleEmpleado.setEdad(30);
        sampleEmpleado.setSexo("Masculino");
        sampleEmpleado.setFechaNacimiento(LocalDate.of(1996, 5, 15));
        sampleEmpleado.setPuesto("Desarrollador Backend");
        sampleEmpleado.setActivo(true);
    }

    @Test
    void getAllEmployees_shouldReturn200AndJsonArray() throws Exception {
        when(service.findAll()).thenReturn(List.of(sampleEmpleado));

        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].primerNombre").value("Juan"))
                .andExpect(jsonPath("$[0].fechaNacimiento").value("15-05-1996"));
    }

    @Test
    void getEmployeeById_whenNotFound_shouldReturn404() throws Exception {
        when(service.findById(99L)).thenThrow(new ResourceNotFoundException("Empleado no encontrado con ID: 99"));

        mockMvc.perform(get("/employees/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void createEmployees_shouldReturn201() throws Exception {
        when(service.saveAll(anyList())).thenReturn(List.of(sampleEmpleado));

        mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(List.of(sampleEmpleado))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void updateEmployees_shouldReturn200() throws Exception {
        when(service.updateAll(anyList())).thenReturn(List.of(sampleEmpleado));

        mockMvc.perform(put("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(List.of(sampleEmpleado))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].primerNombre").value("Juan"));
    }

    @Test
    void deleteEmployee_shouldReturn204() throws Exception {
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/employees/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void searchEmployees_shouldReturn200() throws Exception {
        when(service.searchByName("Juan")).thenReturn(List.of(sampleEmpleado));

        mockMvc.perform(get("/employees/search").param("name", "Juan"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].primerNombre").value("Juan"));
    }
}
