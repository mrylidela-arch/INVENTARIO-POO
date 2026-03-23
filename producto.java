// Producto.java
abstract class Producto {
    String nombre;
    double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Método abstracto que todas las subclases deben implementar
    public abstract void mostrarDetalles();
}