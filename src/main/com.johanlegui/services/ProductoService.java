package services;
import models.Producto;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
public class ProductoService {


    private Map<Integer, Producto> productos = new HashMap<>();
    private int siguienteId = 1;

    public ProductoService() {
        productos.put(1, new Producto(1, "Portátil", 999.99));
        productos.put(2, new Producto(2, "Raton", 25.50));
        productos.put(3, new Producto(3, "Teclado", 89));
        siguienteId=4;
    }

    public List<Producto> obtenerTodos() {
        return new ArrayList<>(productos.values());
    }

    public Producto obtenerPorId(int id) {
        return productos.get(id);
    }

    public Producto crear(Producto producto) {
        producto.setId(siguienteId++);
        productos.put(producto.getId(), producto);
        return producto;
    }

    public Producto actualizar(Producto producto) {
        productos.put(producto.getId(), producto);
        return producto;
    }

    public boolean eliminar(int id) {
        return productos.remove(id) != null;
    }
}