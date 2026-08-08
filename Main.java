public class Main {
    public static void main(String[] args) {

        // Crear catálogo
        CatalogoProductos catalogo = new CatalogoProductos();

        // Instanciar productos
        Producto p1 = new Producto("P001", "Teclado", 1200.0);
        Producto p2 = new Producto("P002", "Mouse", 800.0);

        // Agregar productos al catálogo
        catalogo.agregarProducto(p1);
        catalogo.agregarProducto(p2);

        // Mostrar todos los productos
        catalogo.mostrarProductos();

        // Buscar un producto por ID
        Producto encontrado = catalogo.obtenerProductoPorId("P001");
        System.out.println("Encontrado: " + encontrado);

        // Eliminar un producto
        catalogo.eliminarProducto("P002");

        // Mostrar catálogo actualizado
        System.out.println("\nCatálogo actualizado:");
        catalogo.mostrarProductos();
    }
}