package com.taskFlow.model;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Tarea {

    private Long id;
    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;
    private String estado;
    private String prioridad;
    private String responsable;
    private String fecha;
}

