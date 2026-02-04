package ejerciciosObligatorios.ejercicio1;

import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import io.javalin.http.NotFoundResponse;

public class TareaController {

    private static final TareaService service = new TareaService();

    // GET /tareas
    public static void obtenerTodas(Context ctx) {
        ctx.json(service.obtenerTodas());
        ctx.status(HttpStatus.OK);
    }

    // GET /tareas/{id}
    public static void obtenerPorId(Context ctx) {
        long id = ctx.pathParamAsClass("id", Long.class).get();
        var tarea = service.obtenerPorId(id)
                .orElseThrow(() -> new NotFoundResponse("Tarea no encontrada"));
        ctx.json(tarea);
        ctx.status(HttpStatus.OK);
    }

    // POST /tareas
    public static void crear(Context ctx) {
        TareaRequest req = ctx.bodyValidator(TareaRequest.class)
                .check(r -> r.getTitulo() != null && !r.getTitulo().isBlank(),
                        "El título es obligatorio")
                .get(); // lanza BadRequestResponse si no cumple[web:9][web:15]

        Tarea creada = service.crear(req.getTitulo(), req.getDescripcion());
        ctx.json(creada);
        ctx.status(HttpStatus.CREATED);
    }

    // PUT /tareas/{id}
    public static void actualizar(Context ctx) {
        long id = ctx.pathParamAsClass("id", Long.class).get();

        TareaRequest req = ctx.bodyValidator(TareaRequest.class)
                .check(r -> r.getTitulo() != null && !r.getTitulo().isBlank(),
                        "El título es obligatorio")
                .get();

        var tareaOpt = service.actualizar(id, req.getTitulo(),
                req.getDescripcion(), req.getCompletada());

        Tarea tarea = tareaOpt.orElseThrow(() ->
                new NotFoundResponse("Tarea no encontrada"));

        ctx.json(tarea);
        ctx.status(HttpStatus.OK);
    }

    // DELETE /tareas/{id}
    public static void eliminar(Context ctx) {
        long id = ctx.pathParamAsClass("id", Long.class).get();
        boolean eliminada = service.eliminar(id);
        if (!eliminada) {
            throw new NotFoundResponse("Tarea no encontrada");
        }
        ctx.status(HttpStatus.NO_CONTENT);
    }

    // PATCH /tareas/{id}/completar
    public static void marcarCompletada(Context ctx) {
        long id = ctx.pathParamAsClass("id", Long.class).get();
        var tareaOpt = service.marcarCompletada(id);
        Tarea tarea = tareaOpt.orElseThrow(() ->
                new NotFoundResponse("Tarea no encontrada"));
        ctx.json(tarea);
        ctx.status(HttpStatus.OK);
    }
}
