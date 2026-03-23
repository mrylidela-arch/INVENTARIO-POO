abstract class Producto {
    String nombre;
    double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public abstract void mostrarDetalles();
}

class Electronico extends Producto {
    int garantia;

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

class Alimento extends Producto {
    String fechaCaducidad;

    public Alimento(String nombre, double precio, String fechaCaducidad) {
        super(nombre, precio);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Caducidad: " + fechaCaducidad);
    }
}

class Ropa extends Producto {
    String talla;

    public Ropa(String nombre, double precio, String talla) {
        super(nombre, precio);
        this.talla = talla;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Talla: " + talla);
    }
}

public class Inventario {
    public static void main(String[] args) {
        Producto laptop = new Electronico("Laptop", 15000.0, 24);
        Producto leche = new Alimento("Leche", 25.0, "10/04/2026");
        Producto playera = new Ropa("Playera", 200.0, "M");

        Producto[] productos = { laptop, leche, playera };

        for (Producto p : productos) {
            p.mostrarDetalles();
            System.out.println("-----------------------");
        }
    }
}