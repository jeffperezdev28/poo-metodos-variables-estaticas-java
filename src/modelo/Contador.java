/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public class Contador {
    private static int totalInstancias = 0;

    public Contador() {
        totalInstancias++;
    }
    
    
    public static int getTotalInstancias() {
        return totalInstancias;
    }
}
