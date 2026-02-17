import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        ArrayList<String> lista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int opcion;
        do{
            System.out.println("Lista de la compra");
            System.out.println("1. Añadir producto");
            System.out.println("2. Mostrar lista");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Salir");
            System.out.println("Elige una opcion:");
            opcion= sc.nextInt();
            sc.nextLine();

            switch(opcion){
                case 1:
                    System.out.println("Introduce el nombre del producto:");
                    String producto = sc.nextLine();
                    lista.add(producto);
                    System.out.println("Producto añadido");
                    break;
                case 2:
                    System.out.println("Lista de la compra:");
                    if (lista.isEmpty()){
                        System.out.println("La lista esta vacia");
                    }else{
                        for(int i=0;i<lista.size();i++){
                            System.out.println((i+1)+ ". "+ lista.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.println("Introduce el numero del producto a eliminar:");
                    int indice = sc.nextInt();
                    if (indice>0 && indice <= lista.size()){
                        lista.remove(indice-1);
                        System.out.println("Producto eliminado");
                    }else{
                        System.out.println("Numero invalido");
                    }
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }while(opcion!=4);
        sc.close();
    }
}