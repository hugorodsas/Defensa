import java.io.*;
import java.util.ArrayList;

public class Lector {

    public ArrayList<Producto> cargar(String archivo) throws Exception{
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))){
            return (ArrayList<Producto>) ois.readObject();
        }
    }
}
