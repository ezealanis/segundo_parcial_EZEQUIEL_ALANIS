package modelo;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class GestorTienda {


    
    private boolean guardarTicket(List<ItemCarrito> carrito) {

        BufferedWriter bw = null;
        Boolean resultado = false;

        try {
            FileWriter fw = new FileWriter("ticket.txt");
            bw = new BufferedWriter(fw);

            bw.write(this.generarTicket(carrito));
            bw.flush();
            bw.close();
            resultado = true;

        } catch (IOException e) {
            System.out.println(e);
        } finally {
            try {
                if (bw != null) {
                    bw.close();
                }
            } catch (IOException e) {
                System.out.println(e);
            }
        }
        
        return resultado;
    }
     
    private String generarTicket(List<ItemCarrito> carrito) {

        StringBuilder sb = new StringBuilder();

        sb.append("NOMBRE PRODUCTO       -----------      CANTIDAD ---------      SUBTOTAL\n\n");

        for (ItemCarrito item : carrito) {
            sb.append(item.detalleItem()).append("\n");
        }

        sb.append("\nTOTAL A PAGAR: $").append(String.format("%2.2f", this.getTotalCarrito(carrito)));

        return sb.toString();
    }
    
    

    private double getTotalCarrito(List<ItemCarrito> carrito) {

        double total = 0;

        for (ItemCarrito item : carrito) {
            total += item.getSubTotal();
        }

        return total;
    }

    public void actualizarStock(Producto prod, int cantidad) {

        int nuevoStock = prod.getStock() - cantidad;

        prod.setStock(nuevoStock);
    }

    public boolean validarItem(Producto producto, int cantidad) throws IllegalArgumentException, NullPointerException, StockInsuficienteException {

        if (producto == null) {
            throw new NullPointerException();
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException();
        }
        if (producto.getStock() >= cantidad) {
            return true;
        }

        throw new StockInsuficienteException();
    }

    public boolean confirmarCompra(List<ItemCarrito> carrito) throws CarritoVacioException {

        if (carrito.size() > 0) {
            return this.guardarTicket(carrito);   
        } else {
            throw new CarritoVacioException();
        }
    }
}
