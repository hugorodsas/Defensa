import java.util.List;
import java.util.Scanner;

public class Servicios {
    private List<Producto> productos;
    Scanner sc = new Scanner(System.in);

    public Servicios(List<Producto> productos) {
        this.productos = productos;
    }

    public void añadirProducto(){
        System.out.println("Introduce el nombre del producto:");
        String producto = sc.nextLine();
        for(Producto p : productos){
            if(p.getNombre().equals(producto)){
                System.out.println("Producto ya existe");
                return;
            }
        }

        productos.add(new Producto(producto));

        System.out.println("Producto añadido");
    }

    public void mostrarProductos(){
        System.out.println("Lista de la compra:");
        if (productos.isEmpty()){
            System.out.println("La lista esta vacia");
        }
        for (Producto p : productos){
            System.out.println(p.getNombre());
        }
    }

    public void eliminarProducto(){
        System.out.println("Introduce el nombre del producto:");
        String producto = sc.nextLine();
        for(Producto p : productos){
            if(p.getNombre().equals(producto)){
                productos.remove(p);
                System.out.println("Producto eliminado");
                return;
            }
        }
    }
}

