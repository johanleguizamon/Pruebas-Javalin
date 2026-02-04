package ejercicosOpcionales.e1;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class BlogRepository {

    private static final Map<Integer, Post> posts = new ConcurrentHashMap<>();
    private static final AtomicInteger postIdSeq = new AtomicInteger(1);
    private static final AtomicInteger comentarioIdSeq = new AtomicInteger(1);

    public static Post crearPost(String titulo, String contenido, String autor) {
        int id = postIdSeq.getAndIncrement();
        Post p = new Post(id, titulo, contenido, autor, LocalDateTime.now());
        posts.put(id, p);
        return p;
    }

    public static Post obtenerPost(int id) {
        return posts.get(id);
    }

    public static List<Post> listarPosts() {
        return new ArrayList<>(posts.values());
    }

    public static Comentario agregarComentario(int postId, String autor, String contenido) {
        Post p = posts.get(postId);
        if (p == null) return null;
        int id = comentarioIdSeq.getAndIncrement();
        Comentario c = new Comentario(id, autor, contenido, LocalDateTime.now());
        p.comentarios.add(c);
        return c;
    }

    public static Post actualizarPost(int id, String titulo, String contenido, String autor) {
        Post p = posts.get(id);
        if (p == null) return null;
        if (titulo != null) p.titulo = titulo;
        if (contenido != null) p.contenido = contenido;
        if (autor != null) p.autor = autor;
        return p;
    }

    public static boolean eliminarPost(int id) {
        return posts.remove(id) != null;
    }

    public static List<Comentario> obtenerComentarios(int postId) {
        Post p = posts.get(postId);
        if (p == null) return null;
        return p.comentarios;
    }
}
