package ejercicosOpcionales.e1;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Comentario {
    public int id;
    public String autor;
    public String contenido;
    public LocalDateTime fecha;

    public Comentario(int id, String autor, String contenido, LocalDateTime fecha) {
        this.id = id;
        this.autor = autor;
        this.contenido = contenido;
        this.fecha = fecha;
    }
}

public class Post {
    public int id;
    public String titulo;
    public String contenido;
    public String autor;
    public LocalDateTime fechaPublicacion;
    public List<Comentario> comentarios = new ArrayList<>();

    public Post(int id, String titulo, String contenido, String autor, LocalDateTime fechaPublicacion) {
        this.id = id;
        this.titulo = titulo;
        this.contenido = contenido;
        this.autor = autor;
        this.fechaPublicacion = fechaPublicacion;
    }
}
