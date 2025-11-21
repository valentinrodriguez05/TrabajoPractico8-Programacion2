/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PARTE2;

public class Persona {

    private int edad;

    public Persona(int edad) throws EdadInvalidaException {

        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad fuera de rango permitido.");
        }

        this.edad = edad;
    }

    public int getEdad() {
        return edad;
    }
}
