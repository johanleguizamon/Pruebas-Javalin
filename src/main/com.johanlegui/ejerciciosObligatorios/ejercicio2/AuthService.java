package ejerciciosObligatorios.ejercicio2;

import io.javalin.http.Context;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class AuthService {

    // "BD" en memoria
    private static final Map<String, Usuario> usuarios = new ConcurrentHashMap<>();

    // clave: token, valor: username
    private static final Map<String, String> tokens = new ConcurrentHashMap<>();

    // Hash educativo muy simple (usar BCrypt/Argon2 en la vida real)
    private static String hashPassword(String password) {
        return Integer.toHexString(password.hashCode());
    }

    public static void registrar(Context ctx) {
        var body = ctx.bodyAsClass(Map.class); // o crear un DTO propio
        String username = (String) body.get("username");
        String password = (String) body.get("password");
        String email    = (String) body.get("email");

        if (username == null || password == null || email == null) {
            ctx.status(400).json(Map.of("error", "Faltan campos obligatorios"));
            return;
        }

        if (usuarios.containsKey(username)) {
            ctx.status(409).json(Map.of("error", "Username ya existe"));
            return;
        }

        String passwordHash = hashPassword(password);
        Usuario u = new Usuario(username, passwordHash, email, LocalDateTime.now());
        usuarios.put(username, u);

        ctx.status(201).json(Map.of(
                "mensaje", "Usuario registrado exitosamente",
                "username", username
        ));
    }

    public static void login(Context ctx) {
        var body = ctx.bodyAsClass(Map.class);
        String username = (String) body.get("username");
        String password = (String) body.get("password");

        if (username == null || password == null) {
            ctx.status(400).json(Map.of("error", "Faltan credenciales"));
            return;
        }

        Usuario u = usuarios.get(username);
        if (u == null) {
            ctx.status(401).json(Map.of("error", "Credenciales inválidas"));
            return;
        }

        if (!u.passwordHash.equals(hashPassword(password))) {
            ctx.status(401).json(Map.of("error", "Credenciales inválidas"));
            return;
        }

        // token simple: username_timestamp
        String token = username + "_" + System.currentTimeMillis();
        tokens.put(token, username);

        ctx.status(200).json(Map.of(
                "token", token,
                "username", username
        ));
    }

    public static String validarToken(String token) {
        if (token == null || token.isBlank()) {
            return null;
        }
        // En este ejercicio, simplemente miramos en el mapa
        return tokens.get(token); // devuelve username o null
    }

    public static void obtenerPerfil(Context ctx) {
        // En verificarAutenticacion se habrá guardado el username
        String username = ctx.attribute("username");
        if (username == null) {
            ctx.status(401).json(Map.of("error", "No autorizado. Token requerido"));
            return;
        }

        Usuario u = usuarios.get(username);
        if (u == null) {
            ctx.status(404).json(Map.of("error", "Usuario no encontrado"));
            return;
        }

        ctx.status(200).json(Map.of(
                "username", u.username,
                "email", u.email,
                "fechaRegistro", u.fechaRegistro.toString()
        ));
    }

    public static void verificarAutenticacion(Context ctx) {
        // Leer header Authorization
        String token = ctx.header("Authorization");
        if (token == null || token.isBlank()) {
            ctx.status(401).json(Map.of("error", "No autorizado. Token requerido"));
            ctx.result(""); // corta la cadena de handlers
            return;
        }

        String username = validarToken(token);
        if (username == null) {
            ctx.status(403).json(Map.of("error", "Token inválido o expirado"));
            ctx.result("");
            return;
        }

        // Guardar username en el contexto para usarlo en el handler real
        ctx.attribute("username", username);
    }
}
