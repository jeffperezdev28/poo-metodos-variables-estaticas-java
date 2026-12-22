/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public class Pedido {
    private String cliente;
    private double subtotal;

    public Pedido(String cliente, double subtotal) {
        this.cliente = cliente;
        this.subtotal = subtotal;
    }

    public String getCliente() {
        return cliente;
    }

    public double getSubtotal() {
        return subtotal;
    }


    public static class CalculadoraImpuestos {

        public static double calcularTotal(double subtotal) {
            return calcularTotal(subtotal, 15.0);
        }

        public static double calcularTotal(double subtotal, double porcentajeIva) {
            double iva = subtotal * (porcentajeIva / 100.0);
            return subtotal + iva;
        }
    }
}