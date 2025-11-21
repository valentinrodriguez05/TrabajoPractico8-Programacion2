/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package PARTE1;


public class PayPal implements Pago {

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pagando $" + monto + " con PayPal.");
    }
}
