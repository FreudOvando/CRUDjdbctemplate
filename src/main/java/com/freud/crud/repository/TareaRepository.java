package com.freud.crud.repository;

import com.freud.crud.model.Tarea;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class TareaRepository {

    private final JdbcTemplate jdbcTemplate;

    public TareaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Tarea> MAPPER = (rs, rowNum) -> new Tarea(
            rs.getLong("id"),
            rs.getString("titulo"),
            rs.getString("descripcion"),
            rs.getBoolean("completada"),
            rs.getTimestamp("creada_en") != null
                    ? rs.getTimestamp("creada_en").toLocalDateTime() : null,
            rs.getTimestamp("actualizada_en") != null
                    ? rs.getTimestamp("actualizada_en").toLocalDateTime() : null
    );

    public List<Tarea> findAll() {
        return jdbcTemplate.query(
                "SELECT id, titulo, descripcion, completada, creada_en, actualizada_en " +
                        "FROM tareas ORDER BY id DESC",
                MAPPER);
    }

    public Optional<Tarea> findById(Long id) {
        return jdbcTemplate.query(
                "SELECT id, titulo, descripcion, completada, creada_en, actualizada_en " +
                        "FROM tareas WHERE id = ?",
                MAPPER, id).stream().findFirst();
    }

    public Tarea save(Tarea tarea) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO tareas (titulo, descripcion, completada) VALUES (?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, tarea.getTitulo());
            ps.setString(2, tarea.getDescripcion());
            ps.setBoolean(3, tarea.isCompletada());
            return ps;
        }, keyHolder);
        tarea.setId(keyHolder.getKey().longValue());
        return tarea;
    }

    public int update(Tarea tarea) {
        return jdbcTemplate.update(
                "UPDATE tareas SET titulo = ?, descripcion = ?, completada = ? WHERE id = ?",
                tarea.getTitulo(), tarea.getDescripcion(), tarea.isCompletada(), tarea.getId());
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM tareas WHERE id = ?", id);
    }
}