import io.javalin.Javalin;

import java.util.Map;

public class Ejercicio4JsonJavalin {
    public static void main(String[] args) {
        Javalin app = Javalin.create().start(7070);

        app.get("/usuario", ctx -> {
            Map<String, Object> usuario = Map.of(
                    "id",1,
                    "nombre", "Sebas",
                    "edad", 22
            );
            ctx.json(usuario);
        });

        System.out.println("Servidor iniciado en http://localhost:7070");
        System.out.println("Prueba http://localhost:7070/usuario");
    }
}
