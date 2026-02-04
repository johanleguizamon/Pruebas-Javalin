package ejerciciosObligatorios.ejercicio1;

import io.javalin.Javalin;
import io.javalin.http.BadRequestResponse;
import io.javalin.http.NotFoundResponse;
import io.javalin.http.HttpStatus;

public class App {
    public static void main(String[] args) {
        Javalin app = Javalin.create(config -> {
            config.http.defaultContentType = "application/json";
        });

        // Rutas
        app.get("/tareas", TareaController::obtenerTodas);
        app.get("/tareas/{id}", TareaController::obtenerPorId);
        app.post("/tareas", TareaController::crear);
        app.put("/tareas/{id}", TareaController::actualizar);
        app.delete("/tareas/{id}", TareaController::eliminar);
        app.patch("/tareas/{id}/completar", TareaController::marcarCompletada);

        // Handlers globales simples
        app.exception(NotFoundResponse.class, (e, ctx) -> {
            ctx.status(HttpStatus.NOT_FOUND);
            ctx.json(new ErrorResponse("NOT_FOUND", e.getMessage()));
        });

        app.exception(BadRequestResponse.class, (e, ctx) -> {
            ctx.status(HttpStatus.BAD_REQUEST);
            ctx.json(new ErrorResponse("BAD_REQUEST", e.getMessage()));
        });

        app.exception(Exception.class, (e, ctx) -> {
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR);
            ctx.json(new ErrorResponse("INTERNAL_ERROR", "Error inesperado"));
        });

        app.start(7070);
    }

    static class ErrorResponse {
        public String codigo;
        public String mensaje;

        public ErrorResponse(String codigo, String mensaje) {
            this.codigo = codigo;
            this.mensaje = mensaje;
        }
    }
}
