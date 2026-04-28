package com.taskFlow.controller;

import com.taskFlow.model.Tarea;
import com.taskFlow.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/t1/tareas")
public class TareaController {

    private final TareaService service;

    public TareaController(TareaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Tarea> crear(@Valid @RequestBody Tarea tarea){
        return ResponseEntity.ok(service.crear(tarea));
    }

    @GetMapping
    public List<Tarea> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public Tarea buscar(@PathVariable Long id){
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public Tarea actualizar(@PathVariable Long id, @RequestBody Tarea tarea){
        return service.actualizar(id, tarea);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id){
        service.eliminar(id);
        return ResponseEntity.ok("Tarea eliminada");
    }

    @GetMapping("/ordenadas")
    public List<Tarea> ordenar(){
        return service.ordenarPorPrioridad();
    }
}

