/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import modelo.Pedido;

/**
 *
 * @author ASUS
 */
public class MainPedido {
    public static void main(String[] args) {
        double subtotal = 100.0;

        double totalEcuador = Pedido.CalculadoraImpuestos.calcularTotal(subtotal);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Total con IVA 15% (Actual): $" + totalEcuador);

        double totalOtroIva = Pedido.CalculadoraImpuestos.calcularTotal(subtotal, 12.0);
        System.out.println("Total con IVA 12% (Antiguo): $" + totalOtroIva);
    }
}
