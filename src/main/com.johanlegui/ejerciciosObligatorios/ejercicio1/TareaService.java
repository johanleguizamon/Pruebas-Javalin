package ejerciciosObligatorios.ejercicio1;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class TareaService {

    private final Map<Long, Tarea> tareas = new HashMap<>();
    private final AtomicLong secuenciaId = new AtomicLong(0);

    public List<Tarea> obtenerTodas() {
        return new ArrayList<>(tareas.values());
    }

    public Optional<Tarea> obtenerPorId(long id) {
        return Optional.ofNullable(tareas.get(id));
    }

    public Tarea crear(String titulo, String descripcion) {
        Tarea t = new Tarea();
        t.setId(secuenciaId.incrementAndGet());
        t.setTitulo(titulo);
        t.setDescripcion(descripcion);
        t.setCompletada(false);
        t.setFechaCreacion(LocalDateTime.now());
        tareas.put(t.getId(), t);
        return t;
    }

    public Optional<Tarea> actualizar(long id, String titulo, String descripcion, Boolean completada) {
        Tarea existente = tareas.get(id);
        if (existente == null) return Optional.empty();
        if (titulo != null) existente.setTitulo(titulo);
        if (descripcion != null) existente.setDescripcion(descripcion);
        if (completada != null) existente.setCompletada(completada);
        return Optional.of(existente);
    }

    public boolean eliminar(long id) {
        return tareas.remove(id) != null;
    }

    public Optional<Tarea> marcarCompletada(long id) {
        Tarea existente = tareas.get(id);
        if (existente == null) return Optional.empty();
        existente.setCompletada(true);
        return Optional.of(existente);
    }
}
