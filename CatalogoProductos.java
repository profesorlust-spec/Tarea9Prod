import java.util.HashMap;
import java.util.Map;

public class CatalogoProductos {

    private Map<String, Producto> productos;

    public CatalogoProductos() {
        productos = new HashMap<>();
    }

    // Agrega un producto al catálogo
    public void agregarProducto(Producto producto) {
        productos.put(producto.getId(), producto);
    }

    // Devuelve un producto dado su ID
    public Producto obtenerProductoPorId(String id) {
        return productos.get(id);
    }

    // Elimina un producto por su ID
    public void eliminarProducto(String id) {
        productos.remove(id);
    }

    // Muestra todos los productos almacenados
    public void mostrarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el catálogo.");
        } else {
            for (Producto producto : productos.values()) {
                System.out.println(producto);
            }
        }
    }
}
