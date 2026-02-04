package ejercicosOpcionales.e1;

import io.javalin.http.Context;

import java.util.List;
import java.util.Map;

public class BlogController {

    // GET /posts
    public static void listarPosts(Context ctx) {
        ctx.json(BlogRepository.listarPosts());
    }

    // GET /posts/{id}
    public static void obtenerPost(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Post p = BlogRepository.obtenerPost(id);
        if (p == null) {
            ctx.status(404).json(Map.of("error", "Post no encontrado"));
            return;
        }
        ctx.json(p);
    }

    // POST /posts
    public static void crearPost(Context ctx) {
        var body = ctx.bodyAsClass(Map.class);
        String titulo   = (String) body.get("titulo");
        String contenido = (String) body.get("contenido");
        String autor    = (String) body.get("autor");

        if (titulo == null || contenido == null || autor == null) {
            ctx.status(400).json(Map.of("error", "Faltan campos obligatorios"));
            return;
        }

        Post p = BlogRepository.crearPost(titulo, contenido, autor);
        ctx.status(201).json(p);
    }

    // PUT /posts/{id}
    public static void actualizarPost(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        var body = ctx.bodyAsClass(Map.class);
        String titulo   = (String) body.get("titulo");
        String contenido = (String) body.get("contenido");
        String autor    = (String) body.get("autor");

        Post p = BlogRepository.actualizarPost(id, titulo, contenido, autor);
        if (p == null) {
            ctx.status(404).json(Map.of("error", "Post no encontrado"));
            return;
        }
        ctx.json(p);
    }

    // DELETE /posts/{id}
    public static void eliminarPost(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        boolean eliminado = BlogRepository.eliminarPost(id);
        if (!eliminado) {
            ctx.status(404).json(Map.of("error", "Post no encontrado"));
            return;
        }
        ctx.status(204); // sin cuerpo
    }

    // GET /posts/{id}/comentarios
    public static void obtenerComentarios(Context ctx) {
        int postId = Integer.parseInt(ctx.pathParam("id"));
        List<Comentario> comentarios = BlogRepository.obtenerComentarios(postId);
        if (comentarios == null) {
            ctx.status(404).json(Map.of("error", "Post no encontrado"));
            return;
        }
        ctx.json(comentarios);
    }

    // POST /posts/{id}/comentarios
    public static void agregarComentario(Context ctx) {
        int postId = Integer.parseInt(ctx.pathParam("id"));
        var body = ctx.bodyAsClass(Map.class);
        String autor = (String) body.get("autor");
        String contenido = (String) body.get("contenido");

        if (autor == null || contenido == null) {
            ctx.status(400).json(Map.of("error", "Faltan campos obligatorios"));
            return;
        }

        Comentario c = BlogRepository.agregarComentario(postId, autor, contenido);
        if (c == null) {
            ctx.status(404).json(Map.of("error", "Post no encontrado"));
            return;
        }

        ctx.status(201).json(c);
    }
}
