/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import modelo.Conversor;

/**
 *
 * @author ASUS
 */
public class MainConversor {
    public static void main(String[] args) {
        
        double fahrenheit = Conversor.convertir(25.0);
        System.out.println("25 °C a Fahrenheit: " + fahrenheit + " °F");
        
        double kilometros = Conversor.convertir(1500.0, "km");
        System.out.println("1500 metros a kilómetros: " + kilometros + " km");
    }
}