public class Venta {

    private Medicina medicamento;
    private Cliente cliente;
    private int cantidad;
    private double totalPagar;

    public Venta(Medicina medicamento, Cliente cliente, int cantidad) {
        this.medicamento = medicamento;
        this.cliente = cliente;
        this.cantidad = cantidad;
    }

    public void calcularTotal() {

        double subtotal = medicamento.getPrecio() * cantidad;

        double descuentoMedicamento = medicamento.CalcularDescuento();

        double totalConDescuento = subtotal - descuentoMedicamento;

        System.out.println("\n===== FACTURA =====");
        System.out.println("Clinica & Farmacia San Jeronimo");
        System.out.println("----------------------------");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Medicamento: " + medicamento.getNombre());
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio Unitario: " + medicamento.getPrecio());
        System.out.println("Subtotal: " + subtotal);

        if(descuentoMedicamento > 0){
            System.out.println("Descuento por medicamento generico (10%): -"
                    + descuentoMedicamento);
        }else{
            System.out.println("Medicamento sin descuento");
        }

        if(cliente.isTineSeguro()){
            double descuentoSeguro = totalConDescuento * 0.25;

            System.out.println("Descuento por seguro medico (25%): -"
                    + descuentoSeguro);

            totalConDescuento -= descuentoSeguro;
        }else{
            System.out.println("Cliente sin seguro medico");
        }

        System.out.println("----------------------------");
        System.out.println("TOTAL A PAGAR: " + totalConDescuento);
    }
}