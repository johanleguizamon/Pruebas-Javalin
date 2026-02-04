//Importación de la librería de Javalin
import io.javalin.Javalin;

// GET (select), POST (insert), PUT (update), DELETE (delete)

/*
API REST BÁSICA EN JAVA CON JAVALIN
Aplicación simple que proporciona un endpoint tipo GET
El servidor se inicia en el puerto 7070 con un mensaje de texto plano
 */

//http://localhost:7070/
public class EjemploJavalinBasico {
    public static void main(String[] args) {
        //Creación del endpoint con Javalin en el puerto 7070
        Javalin app = Javalin.create().start(7070);

        //Creación del saludo con texto plano con el metodo GET
        app.get("/", ctx -> {
           ctx.result("Hola desde Javalin");
        });

        System.out.println("Servidor iniciado en http://localhost:7070/");
    }
}
