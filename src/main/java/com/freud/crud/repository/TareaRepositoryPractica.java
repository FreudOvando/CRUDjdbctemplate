package com.freud.crud.repository;

import com.freud.crud.model.Tarea;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TareaRepositoryPractica {

    private final JdbcTemplate jdbcTemplate;

    public TareaRepositoryPractica(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Tarea> findAll() {
        String sql = "SELECT id, titulo, descripcion, completada, creada_en, actualizada_en " +
                "FROM tareas ORDER BY id DESC";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                /* TODO 2: devuelve new Tarea(...) con los 6 campos
                   creada_en  -> getTimestamp(...).toLocalDateTime()
                   actualizada_en -> controla null antes de convertir */
                null
        );
    }
}