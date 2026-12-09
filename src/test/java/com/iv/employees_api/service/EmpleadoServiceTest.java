package com.iv.employees_api.service;


import com.iv.employees_api.exception.ResourceNotFoundException;
import com.iv.employees_api.model.Empleado;
import com.iv.employees_api.repository.EmpleadoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class EmpleadoServiceTest {

    @Mock
    private EmpleadoRepository repository;

    @InjectMocks
    private EmpleadoService service;

    private Empleado sampleEmpleado;

    @BeforeEach
    void setUp() {
        sampleEmpleado = new Empleado();
        sampleEmpleado.setId(1L);
        sampleEmpleado.setPrimerNombre("Juan");
        sampleEmpleado.setSegundoNombre("Carlos");
        sampleEmpleado.setApellidoPaterno("Pérez");
        sampleEmpleado.setApellidoMaterno("López");
        sampleEmpleado.setEdad(30);
        sampleEmpleado.setSexo("Masculino");
        sampleEmpleado.setFechaNacimiento(LocalDate.of(1996, 5, 15));
        sampleEmpleado.setPuesto("Desarrollador Backend");
        sampleEmpleado.setActivo(true);
    }

    @Test
    void findAll_shouldReturnListOfEmployees() {
        when(repository.findAll()).thenReturn(List.of(sampleEmpleado));

        List<Empleado> result = service.findAll();

        assertEquals(1, result.size());
        assertEquals("Juan", result.get(0).getPrimerNombre());
        verify(repository, times(1)).findAll();
    }

    @Test
    void findById_whenExists_shouldReturnEmployee() {
        when(repository.findById(1L)).thenReturn(Optional.of(sampleEmpleado));

        Empleado result = service.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void findById_whenNotExists_shouldThrowResourceNotFoundException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void saveAll_shouldPersistAndReturnEmployees() {
        when(repository.saveAll(anyList())).thenReturn(List.of(sampleEmpleado));

        List<Empleado> result = service.saveAll(List.of(sampleEmpleado));

        assertEquals(1, result.size());
        verify(repository, times(1)).saveAll(anyList());
    }

    @Test
    void updateAll_whenIdMissing_shouldThrowIllegalArgumentException() {
        Empleado missingId = new Empleado();
        missingId.setPuesto("QA");

        assertThrows(IllegalArgumentException.class, () -> service.updateAll(List.of(missingId)));
        verify(repository, never()).save(any());
    }

    @Test
    void delete_whenExists_shouldDeleteEmployee() {
        when(repository.findById(1L)).thenReturn(Optional.of(sampleEmpleado));

        service.delete(1L);

        verify(repository, times(1)).delete(sampleEmpleado);
    }

    @Test
    void searchByName_shouldReturnMatchingEmployees() {
        when(repository.searchByName("Juan")).thenReturn(List.of(sampleEmpleado));

        List<Empleado> result = service.searchByName("Juan");

        assertEquals(1, result.size());
        verify(repository, times(1)).searchByName("Juan");
    }
}
