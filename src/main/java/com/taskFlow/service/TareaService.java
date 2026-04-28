package com.taskFlow.service;

import com.taskFlow.model.Tarea;
import com.taskFlow.repository.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TareaService {

    private final TareaRepository repo;

    public TareaService(TareaRepository repo) {
        this.repo = repo;
    }

    public Tarea crear(Tarea tarea){
        return repo.guardar(tarea);
    }

    public List<Tarea> listar(){
        return repo.listar();
    }

    public Tarea buscar(Long id){
        return repo.buscar(id).orElseThrow();
    }

    public Tarea actualizar(Long id, Tarea tarea){
        return repo.actualizar(id, tarea);
    }

    public void eliminar(Long id){
        repo.eliminar(id);
    }

    public List<Tarea> ordenarPorPrioridad(){
        return repo.listar().stream()
                .sorted(Comparator.comparing(Tarea::getPrioridad))
                .toList();
    }

}
