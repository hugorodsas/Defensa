import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        List<Producto> lista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        String archivo = "listacompra.dat";

        Escritor escritor = new Escritor();
        Lector lector = new Lector();
        Servicios servicios = new Servicios(lista);

        int opcion;
        do{
            System.out.println("Lista de la compra");
            System.out.println("1. Añadir producto");
            System.out.println("2. Mostrar lista");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Guardar lista");
            System.out.println("5. Cargar lista");
            System.out.println("6. Salir");
            System.out.println("Elige una opcion:");
            opcion= sc.nextInt();
            sc.nextLine();

            switch(opcion){
                case 1:
                    servicios.añadirProducto();
                    break;
                case 2:
                    servicios.mostrarProductos();
                    break;
                case 3:
                    servicios.eliminarProducto();
                    break;
                case 4:
                    try{
                        escritor.guardar(lista,archivo);
                        System.out.println("Archivo guardado exitosamente");
                    }catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        lista=lector.cargar(archivo);
                        servicios = new Servicios(lista);
                        for(Producto p: lista){
                            System.out.println(p);
                        }
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }while(opcion!=6);
        sc.close();
    }
}