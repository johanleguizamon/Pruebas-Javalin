package controllers;

import models.Producto;
import services.ProductoService;
import io.javalin.Javalin;
import io.javalin.http.Context;
import java.util.Map;

public class ProductoController {
    private static ProductoService servicio= new ProductoService();

    public static void registrarRutas(Javalin app) {
        app.get("/api/productos", ProductoController::obtenerTodos);
        app.get("/api/productos/{id}", ProductoController::obtenerPorId);
        app.post("/api/productos", ProductoController::crear);
        app.put("/api/productos/{id}", ProductoController::actualizar);
        app.delete("/api/productos/{id}", ProductoController::eliminar);
    }

    private static void obtenerTodos(Context ctx) {
        ctx.json(servicio.obtenerTodos());
    }
    private static void obtenerPorId(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Producto producto = servicio.obtenerPorId(id);
        if(producto != null){
            ctx.json(producto);
        }else{
            ctx.status(400).json(Map.of("error", "El producto no existe"));
        }
    }
    private static void crear(Context ctx) {
        Producto producto = ctx.bodyAsClass(Producto.class);
        if(producto.getNombre() == null || producto.getNombre().trim().isEmpty()){
            ctx.status(400).json(Map.of("error", "El nombre es requerido"));
        }

        if (producto.getPrecio() <= 0){
            ctx.status(400).json(Map.of("error", "El precio debe ser mayor o igual a 0"));
        }

        Producto creado =servicio.crear(producto);
        ctx.status(201).json(creado);
    }

    private static void actualizar(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Producto producto = ctx.bodyAsClass(Producto.class);
        if(servicio.obtenerPorId(id) == null){
            ctx.status(400).json(Map.of("error", "El producto no encontrado"));
        }

        if(producto.getNombre() == null || producto.getNombre().trim().isEmpty()){
            ctx.status(400).json(Map.of("error", "El nombre es requerido"));
        }

        if (producto.getPrecio() <= 0){
            ctx.status(400).json(Map.of("error", "El precio debe ser mayor o igual a 0"));
        }

        producto.setId(id);
        Producto actualizado = servicio.actualizar(producto);
        ctx.status(200).json(actualizado);

    }

    private static void eliminar(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        if(servicio.eliminar(id)){
            ctx.status(204);
        }else {
            ctx.status(404).json(Map.of("error", "El producto no encontrado"));
        }
    }
}