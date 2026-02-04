package ejerciciosObligatorios.ejercicio2;

import io.javalin.Javalin;
import io.javalin.http.Context;

public class Main {
    public static void main(String[] args) {
        Javalin app = Javalin.create(config -> {
            // configuración que necesites
        }).start(7070);

        // Endpoints públicos
        app.post("/auth/registrar", AuthService::registrar);
        app.post("/auth/login", AuthService::login);

        // before() para endpoints protegidos
        app.before("/perfil", AuthService::verificarAutenticacion);

        // Endpoint protegido
        app.get("/perfil", AuthService::obtenerPerfil);
    }
}
