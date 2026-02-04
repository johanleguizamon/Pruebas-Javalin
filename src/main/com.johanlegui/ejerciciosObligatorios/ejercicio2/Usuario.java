package ejerciciosObligatorios.ejercicio2;

import java.time.LocalDateTime;

public class Usuario {
    public String username;
    public String passwordHash;   // educativo: NO guardar en texto plano
    public String email;
    public LocalDateTime fechaRegistro;

    public Usuario(String username, String passwordHash, String email, LocalDateTime fechaRegistro) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
        this.fechaRegistro = fechaRegistro;
    }
}
