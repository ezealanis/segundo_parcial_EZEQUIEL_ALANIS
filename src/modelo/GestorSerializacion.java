package modelo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class GestorSerializacion {

    private static final String ARCHIVO_BINARIO = "productos.dat";

    public static void serializarLista(List<Producto> lista) throws IOException{

        ObjectOutputStream oos = null;

        try {
            FileOutputStream fos = new FileOutputStream(ARCHIVO_BINARIO);
            oos = new ObjectOutputStream(fos);

            oos.writeObject(lista);

        } finally {
            try {
                if (oos != null) {
                    oos.close();
                }
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

    }

    public static List<Producto> deserializar() throws FileNotFoundException, IOException, ClassNotFoundException{

        List<Producto> lista = new ArrayList<>();
        ObjectInputStream ois = null;

        try {
            FileInputStream fis = new FileInputStream(ARCHIVO_BINARIO);
            ois = new ObjectInputStream(fis);

            lista = (List<Producto>) ois.readObject();

        } finally {
            try {
                if (ois != null) {
                    ois.close();
                }
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        return lista;
    }
}
