package com.taskFlow.repository;

import com.taskFlow.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TareaRepository {

    private final Map<Long, Tarea> tareas = new HashMap<>();
    private Long contador = 1L;

    public Tarea guardar(Tarea tarea){
        tarea.setId(contador++);
        tareas.put(tarea.getId(), tarea);
        return tarea;
    }
    public List<Tarea> listar(){
        return new ArrayList<>(tareas.values());
    }

    public Optional<Tarea> buscar(Long id){
        return Optional.ofNullable(tareas.get(id));
    }

    public void eliminar(Long id){
        tareas.remove(id);
    }

    public Tarea actualizar(Long id, Tarea tarea){
        tarea.setId(id);
        tareas.put(id, tarea);
        return tarea;
    }

}
