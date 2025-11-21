/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PARTE1;

public class MainParte1 {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Valentín");

        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(new Producto("Mouse", 12000));
        pedido.agregarProducto(new Producto("Teclado", 35000));

        double total = pedido.calcularTotal();
        System.out.println("Total del pedido: $" + total);

        TarjetaCredito tarjeta = new TarjetaCredito();
        double conDescuento = tarjeta.aplicarDescuento(total);
        tarjeta.procesarPago(conDescuento);

        pedido.cambiarEstado("Pagado");
    }
}
