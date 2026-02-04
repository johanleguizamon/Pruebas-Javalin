import io.javalin.Javalin;
import controllers.ProductoController;
import io.javalin.http.staticfiles.Location;

import java.util.Map;



public class MainEjemplo5Javalin {
    public static void main(String[] args) {
        Javalin app = Javalin.create(config -> {
            config.http.defaultContentType = "application/json";
            config.staticFiles.add(staticFiles -> {
                staticFiles.hostedPath = "/";          // raíz pública
                staticFiles.directory = "/public";     // carpeta dentro de resources
                staticFiles.location = Location.CLASSPATH;
            });
        }).start(7070);

        ProductoController.registrarRutas(app);

        app.exception(IllegalAccessException.class, (e, ctx) -> {
            ctx.status(400).json(Map.of("message", e.getMessage()));
        });

        app.exception(IllegalAccessException.class, (e, ctx) -> {
            ctx.status(500).json(Map.of("message", e.getMessage()));
            e.printStackTrace();
        });

        System.out.println("=".repeat(60));
        System.out.println("CRUD DE PRODUCTOS CON JAVALIN");
        System.out.println("=".repeat(60));
        System.out.println("Servidor iniciado en http://localhost:7070/");
        System.out.println("\nInterfaz web disponible en: ");
        System.out.println(" http://localhost:7070/index.html");
        System.out.println(" GET    /api/productos        - Obtener todos");
        System.out.println(" GET    /api/productos/{id}        - Obtener todos");
        System.out.println(" POST    /api/productos        - Obtener todos");
        System.out.println(" PUT    /api/productos/{id}        - Obtener todos");
        System.out.println(" DELETE    /api/productos/{id}        - Obtener todos");
        System.out.println("=".repeat(60));

    }

}