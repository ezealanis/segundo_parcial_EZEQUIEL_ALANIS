
package modelo;


public class StockInsuficienteException extends Exception {

   

    public StockInsuficienteException() {
        super("No hay stock suficiente para el producto seleccionado.");
    }
}
