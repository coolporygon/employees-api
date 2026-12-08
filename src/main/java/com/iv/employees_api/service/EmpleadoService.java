package com.iv.employees_api.service;

import org.springframework.stereotype.Service;

import com.iv.employees_api.exception.ResourceNotFoundException;
import com.iv.employees_api.model.Empleado;
import com.iv.employees_api.repository.EmpleadoRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class EmpleadoService {

    private static final Logger log = LoggerFactory.getLogger(EmpleadoService.class);
    private final EmpleadoRepository repository;

    public EmpleadoService(EmpleadoRepository repository) {
        this.repository = repository;
    }

    @CircuitBreaker(name = "employeeService")
    @Transactional(readOnly = true)
    public List<Empleado> findAll() {
        log.info("Fetching all employees");
        return repository.findAll();
    }

    @CircuitBreaker(name = "employeeService")
    @Transactional(readOnly = true)
    public Empleado findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encotrado con el ID: "  + id));
    }

    @CircuitBreaker(name = "employeeService")
    @Transactional
    public List<Empleado> saveAll(List<Empleado> empleados){
        log.info("saving {} employee(s)", empleados.size());
        return repository.saveAll(empleados);
    }

    @CircuitBreaker(name = "employeeService")
    @Transactional
    public Empleado update(Long id, Empleado details){
        log.info("Updating employee with ID: {}", id);
        Empleado existing = findById(id);

        if (details.getPrimerNombre() != null) existing.setPrimerNombre(details.getPrimerNombre());
        if (details.getSegundoNombre() != null) existing.setSegundoNombre(details.getSegundoNombre());
        if (details.getApellidoPaterno() != null) existing.setApellidoPaterno(details.getApellidoPaterno());
        if (details.getApellidoMaterno() != null) existing.setApellidoMaterno(details.getApellidoMaterno());
        if (details.getEdad() != null) existing.setEdad(details.getEdad());
        if (details.getSexo() != null) existing.setSexo(details.getSexo());
        if (details.getFechaNacimiento() != null) existing.setFechaNacimiento(details.getFechaNacimiento());
        if (details.getPuesto() != null) existing.setPuesto(details.getPuesto());
        if (details.getActivo() != null) existing.setActivo(details.getActivo());

        return repository.save(existing);
    }

    @CircuitBreaker(name = "employeeService")
    @Transactional
    public void delete(Long id){
        log.info("Deleting employee/empleado with ID: {}", id);
        Empleado existing = findById(id);
        repository.delete(existing);
    }

    @CircuitBreaker(name = "employeeService")
    @Transactional
    public List<Empleado> searchByName(String name){
        log.info("Searching employee by name: {}", name);
        return repository.searchByName(name);
    }

}
