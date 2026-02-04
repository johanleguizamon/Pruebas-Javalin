package ejercicosOpcionales.e1;

import io.javalin.Javalin;

public class Inicio {
    public static void main(String[] args) {
        Javalin app = Javalin.create().start(7070);

        app.get("/posts", BlogController::listarPosts);                         // GET /posts
        app.get("/posts/:id", BlogController::obtenerPost);                     // GET /posts/{id}
        app.post("/posts", BlogController::crearPost);                          // POST /posts
        app.put("/posts/:id", BlogController::actualizarPost);                  // PUT /posts/{id}
        app.delete("/posts/:id", BlogController::eliminarPost);                 // DELETE /posts/{id}

        app.get("/posts/:id/comentarios", BlogController::obtenerComentarios);  // GET /posts/{id}/comentarios
        app.post("/posts/:id/comentarios", BlogController::agregarComentario);  // POST /posts/{id}/comentarios

    }
}
