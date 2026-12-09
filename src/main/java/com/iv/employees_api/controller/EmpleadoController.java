package com.iv.employees_api.controller;

import com.iv.employees_api.model.Empleado;
import com.iv.employees_api.service.EmpleadoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

import static com.iv.employees_api.util.AppConstants.NO_EMPLOYEES_MSG;

@RestController
@RequestMapping("/employees")
@Validated
@Tag(name = "Employees", description = "API Restfull para gestion de empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService service){
        this.empleadoService = service;
    }

    @GetMapping
    @Operation(summary = "Listar todos los empleados")
    public ResponseEntity<List<Empleado>> getAllEmployees() {
        return ResponseEntity.ok(empleadoService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un empleado por su ID")
    public ResponseEntity<Empleado> getEmployeeById(@PathVariable Long id) {
        return ResponseEntity.ok(empleadoService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Dar de alta uno o mas empleados")
    public ResponseEntity<List<Empleado>> createEmployees(
            @RequestBody @NotEmpty(message = NO_EMPLOYEES_MSG) List<@Valid Empleado> empleados){
        return ResponseEntity.status(HttpStatus.CREATED).body(empleadoService.saveAll(empleados));
    }

    @PutMapping
    @Operation(summary = "Actualización de empleados")
    public ResponseEntity<List<Empleado>> updateEmployees(@RequestBody @NotEmpty(message = NO_EMPLOYEES_MSG) List<Empleado> empleados){
        return ResponseEntity.ok(empleadoService.updateAll( empleados));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un empleado por su ID")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){
        empleadoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Operation(summary = "Buscar empleados por el nombre")
    public ResponseEntity<List<Empleado>> searchEmpleados(@RequestParam String name ){
        return ResponseEntity.ok(empleadoService.searchByName(name));
    }









}
