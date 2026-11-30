package com.freud.crud.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class tarea {

    private Long id;
    private String titulo;
    private String descripcion;
    private boolean completada;
    private LocalDateTime creadaEn;
    private LocalDateTime actualizadaEn;
}
