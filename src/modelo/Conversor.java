/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public class Conversor {
    public static double convertir(double celsius){
        return (celsius * 9.0 / 5.0) + 32.0;
    }
    
    public static double convertir(double metros, String unidad){
        if (unidad.equalsIgnoreCase("km")){
            return metros / 1000.0;
        }
        return metros; 
    }
}
