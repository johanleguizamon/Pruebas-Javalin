
import io.javalin.Javalin;

public class Ejercicio3ParametrosJavalin {
    public static void main(String[] args) {
        Javalin app = Javalin.create().start(7070);

        app.get("/saludo/{nombre}", ctx -> {
           String nombre = ctx.pathParam("nombre");
           ctx.result("¡Hola, " + nombre + "!");
        });

        System.out.println("Servidor iniciado en http://localhost:7070");
        System.out.println("Prueba http://localhost:7070/saludo/Sebas");
    }
}
