package ejerciciosObligatorios.ejercicio1;

public class TareaRequest {
    private String titulo;
    private String descripcion;
    private Boolean completada; // para PUT opcional

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Boolean getCompletada() { return completada; }
    public void setCompletada(Boolean completada) { this.completada = completada; }
}
