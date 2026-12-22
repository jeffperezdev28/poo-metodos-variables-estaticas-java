/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import modelo.Contador;

/**
 *
 * @author ASUS
 */
public class MainContador {
    public static void main(String[] args) {
       
        System.out.println("Instancias al inicio: " + Contador.getTotalInstancias());

        Contador c1 = new Contador();
        Contador c2 = new Contador();
        Contador c3 = new Contador();
        
        System.out.println("Instancias creadas: " + Contador.getTotalInstancias());
    }
}