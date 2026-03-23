// Electronico.java
class Electronico extends Producto {
    int garantia; // en meses

    public Electronico(String nombre, double precio, int garantia) {
        super(nombre, precio);
        this.garantia = garantia;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Garantía: " + garantia + " meses");
    }
}
