/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package modelo;

/**
 *
 * @author Eze
 */
public class CarritoVacioException extends Exception {

    public CarritoVacioException() {
        super("No se agrego ningun producto al carrito.");
    }
}
