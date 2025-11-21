/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PARTE2;

public class MainEdad {

    public static void main(String[] args) {

        try {
            Persona p1 = new Persona(25);
            System.out.println("Edad válida: " + p1.getEdad());

            Persona p2 = new Persona(-5); // provoca excepción
        } catch (EdadInvalidaException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        System.out.println("Programa finalizado.");
    }
}
